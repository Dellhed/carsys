package com.example.carsys

import android.Manifest
import android.app.AlertDialog
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothGatt
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import androidx.core.app.ActivityCompat
import cn.wch.ch9140lib.CH9140BluetoothManager
import cn.wch.ch9140lib.callback.CH9140MTUCallback
import cn.wch.ch9140lib.callback.ConnectStatus
import cn.wch.ch9140lib.callback.EnumResult
import cn.wch.ch9140lib.exception.CH9140LibException
import cn.wch.ch9140lib.utils.Location
import io.flutter.embedding.android.FlutterActivity
import io.flutter.plugin.common.BinaryMessenger
import io.flutter.plugin.common.EventChannel
import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel
import java.util.Locale

class ThicknessGaugeBridge(
    private val activity: FlutterActivity,
    messenger: BinaryMessenger,
) : MethodChannel.MethodCallHandler, EventChannel.StreamHandler {
    private val methodChannel = MethodChannel(messenger, "carsys/thickness_gauge/methods")
    private val eventChannel = EventChannel(messenger, "carsys/thickness_gauge/events")
    private val mainHandler = Handler(Looper.getMainLooper())
    private val prefs =
        activity.getSharedPreferences("carsys_thickness_gauge", Context.MODE_PRIVATE)

    private var eventSink: EventChannel.EventSink? = null
    private var pendingAction: (() -> Unit)? = null
    private var scanTimeoutRunnable: Runnable? = null
    private var probeRunnable: Runnable? = null
    private var chooserDialog: AlertDialog? = null
    private var activeMac: String? = null
    private val discoveredDevices = linkedMapOf<String, BluetoothDevice>()

    private var hardwareConnected = false
    private var softwareConnected = false
    private var serialNumber = ""
    private var batteryVoltage = ""
    private var modeLabel = "AUTO"
    private var turboEnabled = false
    private var continuousEnabled = false
    private var lastMeasurementMicrons: Int? = null
    private var lastMeasurementFlags = 0
    private var lastMeasurementOffset = 0
    private var measurementSequence = 0L

    init {
        methodChannel.setMethodCallHandler(this)
        eventChannel.setStreamHandler(this)
    }

    override fun onMethodCall(call: MethodCall, result: MethodChannel.Result) {
        when (call.method) {
            "connect" -> {
                connect()
                result.success(null)
            }

            "disconnect" -> {
                disconnect()
                result.success(null)
            }

            "getState" -> result.success(buildStateEvent("state"))
            else -> result.notImplemented()
        }
    }

    override fun onListen(arguments: Any?, events: EventChannel.EventSink) {
        eventSink = events
        emit(buildStateEvent("state"))
    }

    override fun onCancel(arguments: Any?) {
        eventSink = null
    }

    fun onRequestPermissionsResult(
        requestCode: Int,
        grantResults: IntArray,
    ): Boolean {
        if (requestCode != REQUEST_BLUETOOTH_CODE) {
            return false
        }
        val granted = grantResults.isNotEmpty() && grantResults.all { it == PackageManager.PERMISSION_GRANTED }
        val action = pendingAction
        pendingAction = null
        if (granted) {
            action?.invoke()
        } else {
            emitError("permissions_denied", "Bluetooth permissions were denied.")
        }
        return true
    }

    fun dispose() {
        stopProbe()
        stopScan()
        chooserDialog?.dismiss()
        chooserDialog = null
        eventChannel.setStreamHandler(null)
        methodChannel.setMethodCallHandler(null)
    }

    private fun connect() {
        if (isConnected()) {
            emit(buildStateEvent("connected"))
            return
        }
        if (!initializeManager()) {
            return
        }
        if (!ensurePermissions()) {
            return
        }
        if (!checkBluetoothEnabled()) {
            return
        }
        if (!checkLocationEnabled()) {
            return
        }
        startScan()
    }

    private fun disconnect() {
        stopProbe()
        stopScan()
        activeMac?.let { mac ->
            try {
                CH9140BluetoothManager.getInstance().closeDevice(mac, false)
            } catch (_: CH9140LibException) {
            }
        }
        resetConnectionState(clearMeasurement = false)
        emit(buildStateEvent("disconnected", stateOverride = "disconnected"))
    }

    private fun initializeManager(): Boolean {
        return try {
            CH9140BluetoothManager.getInstance().init(activity.application)
            true
        } catch (error: CH9140LibException) {
            emitError("init_failed", error.message ?: "Failed to initialize Bluetooth manager.")
            false
        }
    }

    private fun ensurePermissions(): Boolean {
        val missingPermissions = requiredPermissions().filter { permission ->
            ActivityCompat.checkSelfPermission(activity, permission) != PackageManager.PERMISSION_GRANTED
        }
        if (missingPermissions.isEmpty()) {
            return true
        }
        pendingAction = { connect() }
        ActivityCompat.requestPermissions(
            activity,
            missingPermissions.toTypedArray(),
            REQUEST_BLUETOOTH_CODE,
        )
        emit(buildStateEvent("requesting_permissions"))
        return false
    }

    private fun requiredPermissions(): List<String> {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            listOf(
                Manifest.permission.BLUETOOTH_CONNECT,
                Manifest.permission.BLUETOOTH_SCAN,
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION,
            )
        } else {
            listOf(
                Manifest.permission.BLUETOOTH,
                Manifest.permission.BLUETOOTH_ADMIN,
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION,
            )
        }
    }

    private fun checkBluetoothEnabled(): Boolean {
        val enabled = BluetoothAdapter.getDefaultAdapter()?.isEnabled == true
        if (!enabled) {
            activity.startActivity(Intent(Settings.ACTION_BLUETOOTH_SETTINGS))
            emitError("bluetooth_disabled", "Enable Bluetooth and try again.")
        }
        return enabled
    }

    private fun checkLocationEnabled(): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            return true
        }
        val enabled = Location.isLocationEnable(activity)
        if (!enabled) {
            activity.startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
            emitError("location_disabled", "Enable location services and try again.")
        }
        return enabled
    }

    private fun startScan() {
        stopScan()
        discoveredDevices.clear()
        emit(buildStateEvent("scanning", stateOverride = "scanning"))
        try {
            CH9140BluetoothManager.getInstance().startEnumDevices(enumResult)
        } catch (error: CH9140LibException) {
            emitError("scan_failed", error.message ?: "Failed to start scan.")
            return
        }

        scanTimeoutRunnable = Runnable {
            stopScan()
            resolveScanResult()
        }.also { runnable ->
            mainHandler.postDelayed(runnable, SCAN_TIMEOUT_MS)
        }
    }

    private fun stopScan() {
        scanTimeoutRunnable?.let(mainHandler::removeCallbacks)
        scanTimeoutRunnable = null
        try {
            CH9140BluetoothManager.getInstance().stopEnumDevices()
        } catch (_: CH9140LibException) {
        }
    }

    private fun resolveScanResult() {
        val savedMac = prefs.getString(KEY_BLE_MAC, null)
        when {
            savedMac != null && discoveredDevices.containsKey(savedMac) -> connectDevice(savedMac)
            discoveredDevices.size == 1 -> connectDevice(discoveredDevices.keys.first())
            discoveredDevices.isEmpty() -> emitError("device_not_found", "Thickness gauge was not found.")
            else -> showDeviceChooser()
        }
    }

    private fun showDeviceChooser() {
        val entries = discoveredDevices.values.toList()
        val labels = entries.map { device ->
            val name = device.name?.takeIf { it.isNotBlank() } ?: "Unknown device"
            "$name\n${device.address}"
        }.toTypedArray()

        mainHandler.post {
            chooserDialog?.dismiss()
            chooserDialog = AlertDialog.Builder(activity)
                .setTitle("Select thickness gauge")
                .setItems(labels) { _, which ->
                    connectDevice(entries[which].address)
                }
                .setOnCancelListener {
                    emit(buildStateEvent("disconnected", stateOverride = "disconnected"))
                }
                .create()
            chooserDialog?.show()
        }
    }

    private fun connectDevice(mac: String) {
        chooserDialog?.dismiss()
        chooserDialog = null
        activeMac = mac
        emit(
            buildStateEvent(
                "connecting",
                stateOverride = "connecting",
                extra = mapOf("deviceMac" to mac),
            ),
        )
        prefs.edit().putString(KEY_BLE_MAC, mac).apply()
        try {
            CH9140BluetoothManager.getInstance().openDevice(mac, CONNECT_TIMEOUT_MS, connectStatus)
        } catch (error: CH9140LibException) {
            emitError("connect_failed", error.message ?: "Failed to connect to the device.")
        }
    }

    private fun startProbe() {
        stopProbe()
        probeRunnable = object : Runnable {
            override fun run() {
                sendRead(CMD_DEV_INFO)
                mainHandler.postDelayed(this, PROBE_INTERVAL_MS)
            }
        }.also { runnable ->
            mainHandler.post(runnable)
        }
    }

    private fun stopProbe() {
        probeRunnable?.let(mainHandler::removeCallbacks)
        probeRunnable = null
    }

    private fun sendRead(command: Int) {
        if (!hardwareConnected) {
            return
        }
        val report = buildReport(command, CMD_READ)
        try {
            val status = CH9140BluetoothManager.getInstance().write(report, REPORT_LEN)
            if (status == 0) {
                disconnect()
            }
        } catch (error: CH9140LibException) {
            emitError("write_failed", error.message ?: "Failed to send command.")
        }
    }

    private fun buildReport(command: Int, status: Int): ByteArray {
        val buffer = ByteArray(REPORT_LEN)
        buffer[0] = 0xFF.toByte()
        buffer[1] = command.toByte()
        buffer[14] = status.toByte()
        buffer[15] = checksum(buffer)
        return buffer
    }

    private fun checksum(data: ByteArray): Byte {
        var sum = 0
        for (index in 1 until REPORT_LEN - 1) {
            sum += data[index].toInt() and 0xFF
        }
        return ((sum.inv() + 1) and 0xFF).toByte()
    }

    private fun handleSerialData(data: ByteArray) {
        if (data.size < REPORT_LEN) {
            return
        }
        var offset = 0
        while (offset + REPORT_LEN <= data.size) {
            val packet = data.copyOfRange(offset, offset + REPORT_LEN)
            parsePacket(packet)
            offset += REPORT_LEN
        }
    }

    private fun parsePacket(packet: ByteArray) {
        if ((packet[0].toInt() and 0xFF) != 0xFF) {
            return
        }
        if (checksum(packet) != packet[15]) {
            return
        }
        val command = packet[1].toInt() and 0xFF
        val words = IntArray(6) { index ->
            val low = packet[2 + (index * 2)].toInt() and 0xFF
            val high = packet[3 + (index * 2)].toInt() and 0xFF
            low or (high shl 8)
        }
        val status = packet[14].toInt() and 0xFF
        updateStatus(status)

        when (command) {
            CMD_DEV_INFO, CMD_PARAM -> {
                softwareConnected = true
                stopProbe()
                serialNumber = "#${String.format(Locale.US, "%04X", words[2] and 0xFFFF)}"
                batteryVoltage = String.format(Locale.US, "%.02f", words[5] / 100.0)
                emit(buildStateEvent("connected"))
            }

            CMD_MEASUREMENT -> {
                lastMeasurementFlags = words[4] and 0x0F
                lastMeasurementOffset = words[5]
                lastMeasurementMicrons = normalizeMeasurement(words[1], words[5])
                measurementSequence += 1
                emit(
                    buildStateEvent(
                        "measurement",
                        extra = mapOf(
                            "measurementMicrons" to lastMeasurementMicrons,
                            "measurementFlags" to lastMeasurementFlags,
                            "measurementOffset" to lastMeasurementOffset,
                            "measurementSequence" to measurementSequence,
                        ),
                    ),
                )
            }

            CMD_ERROR -> emitError("device_error", "The device returned an error.")
        }
    }

    private fun updateStatus(status: Int) {
        modeLabel = when {
            status and STATUS_MODE_FE == STATUS_MODE_FE -> "FE"
            status and STATUS_MODE_NFE == STATUS_MODE_NFE -> "NFE"
            else -> "AUTO"
        }
        continuousEnabled = status and STATUS_CONTINUOUS == STATUS_CONTINUOUS
        turboEnabled = status and STATUS_TURBO == STATUS_TURBO
    }

    private fun normalizeMeasurement(value: Int, offset: Int): Int {
        val normalized = if (offset == 0) value else value - offset
        return if (offset == 0 && normalized < 5) 0 else normalized.coerceAtLeast(0)
    }

    private fun buildStateEvent(
        type: String,
        stateOverride: String? = null,
        extra: Map<String, Any?> = emptyMap(),
    ): Map<String, Any?> {
        val state = stateOverride ?: when {
            isConnected() -> "connected"
            hardwareConnected -> "connecting"
            else -> "disconnected"
        }
        return linkedMapOf<String, Any?>(
            "type" to type,
            "state" to state,
            "deviceMac" to activeMac,
            "serialNumber" to serialNumber,
            "batteryVoltage" to batteryVoltage,
            "modeLabel" to modeLabel,
            "turboEnabled" to turboEnabled,
            "continuousEnabled" to continuousEnabled,
            "measurementMicrons" to lastMeasurementMicrons,
            "measurementFlags" to lastMeasurementFlags,
            "measurementOffset" to lastMeasurementOffset,
            "measurementSequence" to measurementSequence,
        ) + extra
    }

    private fun emitError(code: String, message: String) {
        emit(
            buildStateEvent(
                "error",
                extra = mapOf(
                    "errorCode" to code,
                    "errorMessage" to message,
                ),
            ),
        )
    }

    private fun emit(event: Map<String, Any?>) {
        mainHandler.post {
            eventSink?.success(event)
        }
    }

    private fun resetConnectionState(clearMeasurement: Boolean) {
        hardwareConnected = false
        softwareConnected = false
        serialNumber = ""
        batteryVoltage = ""
        modeLabel = "AUTO"
        turboEnabled = false
        continuousEnabled = false
        if (clearMeasurement) {
            lastMeasurementMicrons = null
            lastMeasurementFlags = 0
            lastMeasurementOffset = 0
        }
    }

    private fun isConnected(): Boolean = hardwareConnected && softwareConnected

    private val enumResult = object : EnumResult {
        override fun onResult(bluetoothDevice: BluetoothDevice, rssi: Int, bytes: ByteArray?) {
            discoveredDevices[bluetoothDevice.address] = bluetoothDevice
        }
    }

    private val connectStatus = object : ConnectStatus {
        override fun OnError(t: Throwable) {
            resetConnectionState(clearMeasurement = false)
            emitError("connect_error", t.message ?: "Unknown Bluetooth error.")
        }

        override fun OnConnecting() {
            emit(buildStateEvent("connecting", stateOverride = "connecting"))
        }

        override fun OnConnectSuccess(mac: String) {
            activeMac = mac
            hardwareConnected = true
            softwareConnected = false
            startProbe()
            try {
                CH9140BluetoothManager.getInstance().setMTU(247, object : CH9140MTUCallback {
                    override fun onMTUChanged(gatt: BluetoothGatt?, mtu: Int, status: Int) {
                    }
                })
            } catch (_: CH9140LibException) {
            }
            emit(
                buildStateEvent(
                    "connecting",
                    stateOverride = "connecting",
                    extra = mapOf("deviceMac" to mac),
                ),
            )
        }

        override fun onInvalidDevice(mac: String) {
            resetConnectionState(clearMeasurement = false)
            emitError("invalid_device", "The selected device is not supported.")
            try {
                CH9140BluetoothManager.getInstance().closeDevice(mac, false)
            } catch (_: CH9140LibException) {
            }
        }

        override fun OnConnectTimeout(mac: String) {
            resetConnectionState(clearMeasurement = false)
            emitError("connect_timeout", "Connection timed out.")
        }

        override fun OnDisconnect(mac: String, status: Int) {
            stopProbe()
            resetConnectionState(clearMeasurement = false)
            emit(
                buildStateEvent(
                    "disconnected",
                    stateOverride = "disconnected",
                    extra = mapOf("disconnectStatus" to status),
                ),
            )
        }

        override fun onSerialReadData(data: ByteArray) {
            handleSerialData(data)
        }
    }

    private companion object {
        const val REQUEST_BLUETOOTH_CODE = 4011
        const val SCAN_TIMEOUT_MS = 3_000L
        const val CONNECT_TIMEOUT_MS = 10_000L
        const val PROBE_INTERVAL_MS = 250L
        const val REPORT_LEN = 16
        const val KEY_BLE_MAC = "ble_mac"

        const val CMD_READ = 0x55
        const val CMD_MEASUREMENT = 0x71
        const val CMD_PARAM = 0x72
        const val CMD_DEV_INFO = 0x81
        const val CMD_ERROR = 0xE0

        const val STATUS_MODE_FE = 0x04
        const val STATUS_MODE_NFE = 0x08
        const val STATUS_CONTINUOUS = 0x40
        const val STATUS_TURBO = 0x80
    }
}
