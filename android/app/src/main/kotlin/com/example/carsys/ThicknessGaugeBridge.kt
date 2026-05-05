package com.example.carsys

import android.Manifest
import android.app.Activity
import android.app.AlertDialog
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothGatt
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.view.WindowManager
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
import java.io.File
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
    private var reconnectRunnable: Runnable? = null
    private var chooserDialog: AlertDialog? = null
    private var activeMac: String? = null
    private val discoveredDevices = linkedMapOf<String, BluetoothDevice>()

    private var userWantsConnection = false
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
    private var softwareVersion = 0
    private var dateProduced = 0
    private var deviceNumber = 0
    private var maxMeasureThickness = 0
    private var lowBatteryThreshold = 0
    private var batteryResult = 0
    private var contrastCurrent = 0
    private var contrastMax = 0
    private var contrastMin = 0
    private var contrastDefault = 0
    private var contrastType = 0
    private var galvanizedCurrent = 0
    private var galvanizedMax = 0
    private var galvanizedMin = 0
    private var galvanizedDefault = 0
    private var galvanizedDivisor = 0
    private var galvanizedEnabled = false
    private var galvanizedEnabledFunction = false
    private var galvanizedInversion = false
    private var magneticCurrent = 0
    private var magneticMax = 0
    private var magneticMin = 0
    private var magneticDefault = 0
    private var magneticDivisor = 0
    private var magneticEnabled = false
    private var magneticEnabledFunction = false
    private var magneticInversion = false
    private var calibrationFeValues = IntArray(10)
    private var calibrationFeDisplays = IntArray(10)
    private var calibrationNfeValues = IntArray(10)
    private var calibrationNfeDisplays = IntArray(10)
    private var calibrationPendingResult: MethodChannel.Result? = null
    private var calibrationPendingType: String? = null
    private var imagePickPendingResult: MethodChannel.Result? = null
    private val pendingReads = mutableMapOf<Int, MutableList<PendingRead>>()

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
                disconnect(userInitiated = true)
                result.success(null)
            }

            "setKeepScreenOn" -> {
                setKeepScreenOn(call.argument<Boolean>("enabled") == true)
                result.success(null)
            }

            "getState" -> result.success(buildStateEvent("state"))
            "openUrl" -> {
                val url = call.argument<String>("url")
                if (url.isNullOrBlank()) {
                    result.error("invalid_url", "URL is required.", null)
                } else {
                    try {
                        activity.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                        result.success(null)
                    } catch (error: Throwable) {
                        result.error("open_url_failed", error.message, null)
                    }
                }
            }

            "openAppSettings" -> {
                try {
                    val intent = Intent(
                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                        Uri.parse("package:${activity.packageName}"),
                    )
                    activity.startActivity(intent)
                    result.success(null)
                } catch (error: Throwable) {
                    result.error("open_settings_failed", error.message, null)
                }
            }

            "pickImageFromGallery" -> pickImageFromGallery(result)

            "getAppInfo" -> result.success(buildAppInfoMap())
            "readDeviceInfo" -> awaitCommand(CMD_DEV_INFO, result, ::buildDeviceInfoMap) {
                sendRead(CMD_DEV_INFO)
            }

            "readGalvanizationDetector" ->
                awaitCommand(CMD_GALVANIZED_DETECTOR, result, ::buildGalvanizationMap) {
                    sendRead(CMD_GALVANIZED_DETECTOR)
                }

            "writeGalvanizationDetector" -> {
                val value = call.argument<Int>("value") ?: 0
                sendWrite(CMD_GALVANIZED_DETECTOR, intArrayOf(value))
                result.success(null)
            }

            "readMagneticPuttyDetector" ->
                awaitCommand(CMD_MAGNETIC_PUTTY_DETECTOR, result, ::buildMagneticMap) {
                    sendRead(CMD_MAGNETIC_PUTTY_DETECTOR)
                }

            "writeMagneticPuttyDetector" -> {
                val value = call.argument<Int>("value") ?: 0
                sendWrite(CMD_MAGNETIC_PUTTY_DETECTOR, intArrayOf(value))
                result.success(null)
            }

            "readCalibration" -> readCalibration(call.argument<String>("type"), result)
            "clearCalibration" -> {
                clearCalibration(call.argument<String>("type"))
                result.success(null)
            }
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

    fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?,
    ): Boolean {
        if (requestCode != REQUEST_IMAGE_PICK_CODE) {
            return false
        }
        val result = imagePickPendingResult ?: return true
        imagePickPendingResult = null
        if (resultCode != Activity.RESULT_OK) {
            result.success(null)
            return true
        }
        val uri = data?.data
        if (uri == null) {
            result.success(null)
            return true
        }
        try {
            result.success(copyPickedImage(uri))
        } catch (error: Throwable) {
            result.error("pick_image_failed", error.message, null)
        }
        return true
    }

    fun dispose() {
        imagePickPendingResult?.success(null)
        imagePickPendingResult = null
        stopReconnect()
        stopProbe()
        stopScan()
        chooserDialog?.dismiss()
        chooserDialog = null
        eventChannel.setStreamHandler(null)
        methodChannel.setMethodCallHandler(null)
    }

    private fun pickImageFromGallery(result: MethodChannel.Result) {
        if (imagePickPendingResult != null) {
            result.error("pick_image_in_progress", "Image picker is already open.", null)
            return
        }
        imagePickPendingResult = result
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "image/*"
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
        }
        try {
            activity.startActivityForResult(intent, REQUEST_IMAGE_PICK_CODE)
        } catch (error: Throwable) {
            imagePickPendingResult = null
            result.error("pick_image_failed", error.message, null)
        }
    }

    private fun copyPickedImage(uri: Uri): String {
        try {
            activity.contentResolver.takePersistableUriPermission(
                uri,
                Intent.FLAG_GRANT_READ_URI_PERMISSION,
            )
        } catch (_: Throwable) {
        }
        val imageDir = File(activity.filesDir, "picked_images").also { dir ->
            if (!dir.exists()) {
                dir.mkdirs()
            }
        }
        val file = File(imageDir, "image_${System.currentTimeMillis()}.jpg")
        activity.contentResolver.openInputStream(uri).use { input ->
            requireNotNull(input) { "Unable to open selected image." }
            file.outputStream().use { output ->
                input.copyTo(output)
            }
        }
        return file.absolutePath
    }

    private fun connect() {
        userWantsConnection = true
        stopReconnect()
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

    private fun disconnect(userInitiated: Boolean = false) {
        if (userInitiated) {
            userWantsConnection = false
            stopReconnect()
        }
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

    private fun scheduleReconnect() {
        if (!userWantsConnection || reconnectRunnable != null) {
            return
        }
        reconnectRunnable = Runnable {
            reconnectRunnable = null
            if (userWantsConnection && !isConnected()) {
                connect()
            }
        }.also { runnable ->
            mainHandler.postDelayed(runnable, RECONNECT_DELAY_MS)
        }
    }

    private fun stopReconnect() {
        reconnectRunnable?.let(mainHandler::removeCallbacks)
        reconnectRunnable = null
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
            discoveredDevices.isEmpty() -> emitError("device_not_found", "Толщиномер не найден")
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

    private fun awaitCommand(
        command: Int,
        result: MethodChannel.Result,
        mapper: () -> Map<String, Any?>,
        action: () -> Unit,
    ) {
        if (!isConnected()) {
            result.error("not_connected", "Thickness gauge is not connected.", null)
            return
        }
        val timeoutRunnable = Runnable {
            val list = pendingReads[command]
            list?.removeAll { pending -> pending.result == result }
            if (list.isNullOrEmpty()) {
                pendingReads.remove(command)
            }
            result.error("timeout", "Timed out waiting for device response.", null)
        }
        pendingReads.getOrPut(command) { mutableListOf() }.add(
            PendingRead(result, mapper, timeoutRunnable),
        )
        mainHandler.postDelayed(timeoutRunnable, COMMAND_TIMEOUT_MS)
        action()
    }

    private fun resolvePending(command: Int) {
        val list = pendingReads.remove(command) ?: return
        list.forEach { pending ->
            mainHandler.removeCallbacks(pending.timeoutRunnable)
            mainHandler.post {
                pending.result.success(pending.mapper())
            }
        }
    }

    private fun readCalibration(
        type: String?,
        result: MethodChannel.Result,
    ) {
        if (!isConnected()) {
            result.error("not_connected", "Thickness gauge is not connected.", null)
            return
        }
        calibrationPendingResult = result
        calibrationPendingType = if (type.equals("Fe", ignoreCase = true)) "Fe" else "NFe"
        if (calibrationPendingType == "Fe") {
            calibrationFeValues = IntArray(10)
            calibrationFeDisplays = IntArray(10)
            sendRead(CMD_DEV_FE_CAL, intArrayOf(0, 0, 0, 0, 0, PACK_1))
        } else {
            calibrationNfeValues = IntArray(10)
            calibrationNfeDisplays = IntArray(10)
            sendRead(CMD_DEV_NFE_CAL, intArrayOf(0, 0, 0, 0, 0, PACK_1))
        }
    }

    private fun clearCalibration(type: String?) {
        if (!hardwareConnected) {
            return
        }
        if (type.equals("Fe", ignoreCase = true)) {
            sendWrite(CMD_DEV_FE_CAL, intArrayOf(0, 0, 0, 0, 0, PACK_1))
        } else {
            sendWrite(CMD_DEV_NFE_CAL, intArrayOf(0, 0, 0, 0, 0, PACK_1))
        }
    }

    private fun setKeepScreenOn(enabled: Boolean) {
        activity.runOnUiThread {
            if (enabled) {
                activity.window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            } else {
                activity.window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            }
        }
    }

    private fun sendRead(command: Int) {
        if (!hardwareConnected) {
            return
        }
        sendRead(command, null)
    }

    private fun sendRead(command: Int, words: IntArray?) {
        if (!hardwareConnected) {
            return
        }
        val report = buildReport(command, CMD_READ, words)
        try {
            val status = CH9140BluetoothManager.getInstance().write(report, REPORT_LEN)
            if (status == 0) {
                disconnect()
            }
        } catch (error: CH9140LibException) {
            emitError("write_failed", error.message ?: "Failed to send command.")
        }
    }

    private fun sendWrite(command: Int, words: IntArray?) {
        if (!hardwareConnected) {
            return
        }
        val report = buildReport(command, CMD_WRITE, words)
        try {
            val status = CH9140BluetoothManager.getInstance().write(report, REPORT_LEN)
            if (status == 0) {
                disconnect()
            }
        } catch (error: CH9140LibException) {
            emitError("write_failed", error.message ?: "Failed to send command.")
        }
    }

    private fun setWord(
        buffer: ByteArray,
        index: Int,
        value: Int,
    ) {
        val lowIndex = 2 + (index * 2)
        buffer[lowIndex] = (value and 0xFF).toByte()
        buffer[lowIndex + 1] = ((value shr 8) and 0xFF).toByte()
    }

    private fun buildReport(
        command: Int,
        status: Int,
        words: IntArray? = null,
    ): ByteArray {
        val buffer = ByteArray(REPORT_LEN)
        buffer[0] = 0xFF.toByte()
        buffer[1] = command.toByte()
        words?.forEachIndexed { index, value ->
            if (index < 6) {
                setWord(buffer, index, value)
            }
        }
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
                softwareVersion = words[0]
                dateProduced = words[1]
                deviceNumber = words[2]
                maxMeasureThickness = words[3]
                lowBatteryThreshold = words[4]
                batteryResult = words[5]
                softwareConnected = true
                stopProbe()
                serialNumber = "#${String.format(Locale.US, "%04X", words[2] and 0xFFFF)}"
                batteryVoltage = String.format(Locale.US, "%.02f", words[5] / 100.0)
                emit(buildStateEvent("connected"))
                resolvePending(command)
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

            CMD_GALVANIZED_DETECTOR -> {
                galvanizedCurrent = words[0]
                galvanizedMax = words[1]
                galvanizedMin = words[2]
                galvanizedDefault = words[3]
                galvanizedDivisor = words[4]
                galvanizedEnabled = (words[5] and DETECTOR_ENABLED) == DETECTOR_ENABLED
                galvanizedEnabledFunction =
                    (words[5] and DETECTOR_ENABLED_FUNC) == DETECTOR_ENABLED_FUNC
                galvanizedInversion = (words[5] and DETECTOR_DIR) == DETECTOR_DIR
                resolvePending(command)
            }

            CMD_MAGNETIC_PUTTY_DETECTOR -> {
                magneticCurrent = words[0]
                magneticMax = words[1]
                magneticMin = words[2]
                magneticDefault = words[3]
                magneticDivisor = words[4]
                magneticEnabled = (words[5] and DETECTOR_ENABLED) == DETECTOR_ENABLED
                magneticEnabledFunction =
                    (words[5] and DETECTOR_ENABLED_FUNC) == DETECTOR_ENABLED_FUNC
                magneticInversion = (words[5] and DETECTOR_DIR) == DETECTOR_DIR
                resolvePending(command)
            }

            CMD_DEV_FE_CAL -> handleCalibrationPacket(words, true)
            CMD_DEV_NFE_CAL -> handleCalibrationPacket(words, false)
            CMD_ERROR -> emitError("device_error", "The device returned an error.")
        }
    }

    private fun handleCalibrationPacket(
        words: IntArray,
        isFe: Boolean,
    ) {
        val pack = words[5]
        val values = if (isFe) calibrationFeValues else calibrationNfeValues
        val displays = if (isFe) calibrationFeDisplays else calibrationNfeDisplays
        when (pack) {
            PACK_1 -> {
                for (index in 0..4) {
                    values[index] = words[index]
                }
                sendRead(if (isFe) CMD_DEV_FE_CAL else CMD_DEV_NFE_CAL, intArrayOf(0, 0, 0, 0, 0, PACK_2))
            }

            PACK_2 -> {
                for (index in 0..4) {
                    values[index + 5] = words[index]
                }
                sendRead(if (isFe) CMD_DEV_FE_CAL else CMD_DEV_NFE_CAL, intArrayOf(0, 0, 0, 0, 0, PACK_3))
            }

            PACK_3 -> {
                for (index in 0..4) {
                    displays[index] = words[index]
                }
                sendRead(if (isFe) CMD_DEV_FE_CAL else CMD_DEV_NFE_CAL, intArrayOf(0, 0, 0, 0, 0, PACK_4))
            }

            PACK_4 -> {
                for (index in 0..4) {
                    displays[index + 5] = words[index]
                }
                val pendingResult = calibrationPendingResult
                val expectedType = calibrationPendingType
                if (pendingResult != null &&
                    ((isFe && expectedType == "Fe") || (!isFe && expectedType == "NFe"))
                ) {
                    calibrationPendingResult = null
                    calibrationPendingType = null
                    mainHandler.post {
                        pendingResult.success(buildCalibrationMap(isFe))
                    }
                }
            }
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

    private fun buildAppInfoMap(): Map<String, Any?> {
        val packageInfo = activity.packageManager.getPackageInfo(activity.packageName, 0)
        return linkedMapOf(
            "appName" to activity.applicationInfo.loadLabel(activity.packageManager).toString(),
            "packageName" to activity.packageName,
            "versionName" to (packageInfo.versionName ?: ""),
        )
    }

    private fun buildDeviceInfoMap(): Map<String, Any?> {
        return linkedMapOf(
            "serialNumber" to serialNumber,
            "deviceName" to resolveDeviceName(),
            "softwareVersionHex" to toHex(softwareVersion),
            "dateProducedHex" to toHex(dateProduced),
            "deviceNumberHex" to toHex(deviceNumber),
            "maxMeasureThickness" to maxMeasureThickness,
            "lowBatteryThreshold" to lowBatteryThreshold,
            "batteryResult" to batteryResult,
        )
    }

    private fun buildGalvanizationMap(): Map<String, Any?> {
        return linkedMapOf(
            "current" to galvanizedCurrent,
            "max" to galvanizedMax,
            "min" to galvanizedMin,
            "defaultValue" to galvanizedDefault,
            "divisor" to galvanizedDivisor,
            "enabled" to galvanizedEnabled,
            "enabledFunction" to galvanizedEnabledFunction,
            "inversion" to galvanizedInversion,
        )
    }

    private fun buildMagneticMap(): Map<String, Any?> {
        return linkedMapOf(
            "current" to magneticCurrent,
            "max" to magneticMax,
            "min" to magneticMin,
            "defaultValue" to magneticDefault,
            "divisor" to magneticDivisor,
            "enabled" to magneticEnabled,
            "enabledFunction" to magneticEnabledFunction,
            "inversion" to magneticInversion,
        )
    }

    private fun buildCalibrationMap(isFe: Boolean): Map<String, Any?> {
        return linkedMapOf(
            "values" to (if (isFe) calibrationFeValues else calibrationNfeValues).toList(),
            "displays" to (if (isFe) calibrationFeDisplays else calibrationNfeDisplays).toList(),
        )
    }

    private fun resolveDeviceName(): String {
        return when ((softwareVersion shr 8) and 0xFF) {
            0x1F -> "CarSys Avtopodbor"
            0x2F -> "CarSys Avtoexpert"
            else -> "DPM"
        }
    }

    private fun toHex(value: Int): String = String.format(Locale.US, "%04X", value and 0xFFFF)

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
            userWantsConnection = false
            stopReconnect()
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
            scheduleReconnect()
        }

        override fun onSerialReadData(data: ByteArray) {
            handleSerialData(data)
        }
    }

    private data class PendingRead(
        val result: MethodChannel.Result,
        val mapper: () -> Map<String, Any?>,
        val timeoutRunnable: Runnable,
    )

    private companion object {
        const val REQUEST_BLUETOOTH_CODE = 4011
        const val REQUEST_IMAGE_PICK_CODE = 4012
        const val SCAN_TIMEOUT_MS = 3_000L
        const val CONNECT_TIMEOUT_MS = 10_000L
        const val RECONNECT_DELAY_MS = 1_000L
        const val PROBE_INTERVAL_MS = 250L
        const val COMMAND_TIMEOUT_MS = 2_500L
        const val REPORT_LEN = 16
        const val KEY_BLE_MAC = "ble_mac"

        const val CMD_READ = 0x55
        const val CMD_WRITE = 0xAA
        const val CMD_MEASUREMENT = 0x71
        const val CMD_PARAM = 0x72
        const val CMD_DEV_INFO = 0x81
        const val CMD_GALVANIZED_DETECTOR = 0x84
        const val CMD_MAGNETIC_PUTTY_DETECTOR = 0x85
        const val CMD_DEV_FE_CAL = 0x87
        const val CMD_DEV_NFE_CAL = 0x88
        const val CMD_ERROR = 0xE0

        const val PACK_1 = 0x01
        const val PACK_2 = 0x02
        const val PACK_3 = 0x11
        const val PACK_4 = 0x12

        const val DETECTOR_ENABLED = 0x01
        const val DETECTOR_ENABLED_FUNC = 0x02
        const val DETECTOR_DIR = 0x04

        const val STATUS_MODE_FE = 0x04
        const val STATUS_MODE_NFE = 0x08
        const val STATUS_CONTINUOUS = 0x40
        const val STATUS_TURBO = 0x80
    }
}
