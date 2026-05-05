import 'dart:async';

import 'package:flutter/foundation.dart';
import 'package:flutter/services.dart';

enum ThicknessGaugeConnectionState {
  disconnected,
  scanning,
  connecting,
  connected,
}

class DeviceInfoSnapshot {
  const DeviceInfoSnapshot({
    required this.serialNumber,
    required this.deviceName,
    required this.softwareVersionHex,
    required this.dateProducedHex,
    required this.deviceNumberHex,
    required this.maxMeasureThickness,
    required this.lowBatteryThreshold,
    required this.batteryResult,
  });

  final String serialNumber;
  final String deviceName;
  final String softwareVersionHex;
  final String dateProducedHex;
  final String deviceNumberHex;
  final int maxMeasureThickness;
  final int lowBatteryThreshold;
  final int batteryResult;
}

class DeviceDetectorSnapshot {
  const DeviceDetectorSnapshot({
    required this.current,
    required this.max,
    required this.min,
    required this.defaultValue,
    required this.divisor,
    required this.enabled,
    required this.enabledFunction,
    required this.inversion,
  });

  final int current;
  final int max;
  final int min;
  final int defaultValue;
  final int divisor;
  final bool enabled;
  final bool enabledFunction;
  final bool inversion;
}

class DeviceCalibrationSnapshot {
  const DeviceCalibrationSnapshot({
    required this.values,
    required this.displays,
  });

  final List<int> values;
  final List<int> displays;
}

class AppInfoSnapshot {
  const AppInfoSnapshot({
    required this.appName,
    required this.packageName,
    required this.versionName,
  });

  final String appName;
  final String packageName;
  final String versionName;
}

class ThicknessGaugeService extends ChangeNotifier {
  ThicknessGaugeService() {
    _subscription = _events.receiveBroadcastStream().listen(
      _handleEvent,
      onError: (Object error) {
        _errorMessage = error.toString();
        notifyListeners();
      },
    );
  }

  static const MethodChannel _methods =
      MethodChannel('carsys/thickness_gauge/methods');
  static const EventChannel _events =
      EventChannel('carsys/thickness_gauge/events');

  late final StreamSubscription<dynamic> _subscription;

  ThicknessGaugeConnectionState _connectionState =
      ThicknessGaugeConnectionState.disconnected;
  String _serialNumber = '';
  String _batteryVoltage = '';
  String _modeLabel = 'AUTO';
  bool _turboEnabled = false;
  bool _continuousEnabled = false;
  int? _lastMeasurementMicrons;
  int _lastMeasurementFlags = 0;
  int _lastMeasurementOffset = 0;
  int _measurementSequence = 0;
  String? _errorMessage;
  String? _errorCode;
  int _errorSequence = 0;
  bool _initialized = false;

  ThicknessGaugeConnectionState get connectionState => _connectionState;
  String get serialNumber => _serialNumber;
  String get batteryVoltage => _batteryVoltage;
  String get modeLabel => _modeLabel;
  bool get turboEnabled => _turboEnabled;
  bool get continuousEnabled => _continuousEnabled;
  int? get lastMeasurementMicrons => _lastMeasurementMicrons;
  int get lastMeasurementFlags => _lastMeasurementFlags;
  int get lastMeasurementOffset => _lastMeasurementOffset;
  int get measurementSequence => _measurementSequence;
  String? get errorMessage => _errorMessage;
  String? get errorCode => _errorCode;
  int get errorSequence => _errorSequence;
  bool get isConnected => _connectionState == ThicknessGaugeConnectionState.connected;

  Future<void> initialize() async {
    if (_initialized) {
      return;
    }
    _initialized = true;
    final dynamic response = await _methods.invokeMethod<dynamic>('getState');
    if (response is Map<Object?, Object?>) {
      _applyMap(response);
      notifyListeners();
    }
  }

  Future<void> connect() async {
    await initialize();
    _errorMessage = null;
    _errorCode = null;
    await _methods.invokeMethod<void>('connect');
  }

  Future<void> disconnect() async {
    await _methods.invokeMethod<void>('disconnect');
  }

  Future<void> setKeepScreenOn(bool enabled) async {
    await _methods.invokeMethod<void>(
      'setKeepScreenOn',
      <String, Object?>{'enabled': enabled},
    );
  }

  Future<void> openUrl(String url) async {
    await _methods.invokeMethod<void>(
      'openUrl',
      <String, Object?>{'url': url},
    );
  }

  Future<void> openAppSettings() async {
    await _methods.invokeMethod<void>('openAppSettings');
  }

  static Future<String?> pickImageFromGallery() async {
    return _methods.invokeMethod<String>('pickImageFromGallery');
  }

  Future<AppInfoSnapshot> getAppInfo() async {
    final Map<Object?, Object?> response =
        await _invokeMap('getAppInfo');
    return AppInfoSnapshot(
      appName: (response['appName'] as String?) ?? 'CarSys',
      packageName: (response['packageName'] as String?) ?? '',
      versionName: (response['versionName'] as String?) ?? '',
    );
  }

  Future<DeviceInfoSnapshot> readDeviceInfo() async {
    final Map<Object?, Object?> response = await _invokeMap('readDeviceInfo');
    return DeviceInfoSnapshot(
      serialNumber: (response['serialNumber'] as String?) ?? '--',
      deviceName: (response['deviceName'] as String?) ?? 'DPM',
      softwareVersionHex: (response['softwareVersionHex'] as String?) ?? '0000',
      dateProducedHex: (response['dateProducedHex'] as String?) ?? '0000',
      deviceNumberHex: (response['deviceNumberHex'] as String?) ?? '0000',
      maxMeasureThickness: (response['maxMeasureThickness'] as int?) ?? 0,
      lowBatteryThreshold: (response['lowBatteryThreshold'] as int?) ?? 0,
      batteryResult: (response['batteryResult'] as int?) ?? 0,
    );
  }

  Future<DeviceDetectorSnapshot> readGalvanizationDetector() async {
    final Map<Object?, Object?> response =
        await _invokeMap('readGalvanizationDetector');
    return _detectorFromMap(response);
  }

  Future<void> writeGalvanizationDetector(int value) async {
    await _methods.invokeMethod<void>(
      'writeGalvanizationDetector',
      <String, Object?>{'value': value},
    );
  }

  Future<DeviceDetectorSnapshot> readMagneticPuttyDetector() async {
    final Map<Object?, Object?> response =
        await _invokeMap('readMagneticPuttyDetector');
    return _detectorFromMap(response);
  }

  Future<void> writeMagneticPuttyDetector(int value) async {
    await _methods.invokeMethod<void>(
      'writeMagneticPuttyDetector',
      <String, Object?>{'value': value},
    );
  }

  Future<DeviceCalibrationSnapshot> readCalibration({
    required bool isFe,
  }) async {
    final Map<Object?, Object?> response = await _invokeMap(
      'readCalibration',
      <String, Object?>{'type': isFe ? 'Fe' : 'NFe'},
    );
    return DeviceCalibrationSnapshot(
      values: _readIntList(response['values']),
      displays: _readIntList(response['displays']),
    );
  }

  Future<void> clearCalibration({
    required bool isFe,
  }) async {
    await _methods.invokeMethod<void>(
      'clearCalibration',
      <String, Object?>{'type': isFe ? 'Fe' : 'NFe'},
    );
  }

  void _handleEvent(dynamic event) {
    if (event is Map<Object?, Object?>) {
      _applyMap(event);
      notifyListeners();
    }
  }

  void _applyMap(Map<Object?, Object?> data) {
    final String? state = data['state'] as String?;
    _connectionState = switch (state) {
      'connected' => ThicknessGaugeConnectionState.connected,
      'connecting' => ThicknessGaugeConnectionState.connecting,
      'scanning' => ThicknessGaugeConnectionState.scanning,
      _ => ThicknessGaugeConnectionState.disconnected,
    };
    _serialNumber = (data['serialNumber'] as String?) ?? _serialNumber;
    _batteryVoltage = (data['batteryVoltage'] as String?) ?? _batteryVoltage;
    _modeLabel = (data['modeLabel'] as String?) ?? _modeLabel;
    _turboEnabled = (data['turboEnabled'] as bool?) ?? _turboEnabled;
    _continuousEnabled =
        (data['continuousEnabled'] as bool?) ?? _continuousEnabled;
    _lastMeasurementMicrons =
        (data['measurementMicrons'] as int?) ?? _lastMeasurementMicrons;
    _lastMeasurementFlags =
        (data['measurementFlags'] as int?) ?? _lastMeasurementFlags;
    _lastMeasurementOffset =
        (data['measurementOffset'] as int?) ?? _lastMeasurementOffset;
    _measurementSequence =
        (data['measurementSequence'] as int?) ?? _measurementSequence;
    _errorMessage = data['errorMessage'] as String?;
    _errorCode = data['errorCode'] as String?;
    if (_errorMessage != null || _errorCode != null) {
      _errorSequence += 1;
    }
  }

  Future<Map<Object?, Object?>> _invokeMap(
    String method, [
    Map<String, Object?>? arguments,
  ]) async {
    final dynamic response =
        await _methods.invokeMethod<dynamic>(method, arguments);
    if (response is Map<Object?, Object?>) {
      return response;
    }
    throw PlatformException(
      code: 'invalid_response',
      message: 'Unexpected response for $method',
    );
  }

  DeviceDetectorSnapshot _detectorFromMap(Map<Object?, Object?> response) {
    return DeviceDetectorSnapshot(
      current: (response['current'] as int?) ?? 0,
      max: (response['max'] as int?) ?? 0,
      min: (response['min'] as int?) ?? 0,
      defaultValue: (response['defaultValue'] as int?) ?? 0,
      divisor: (response['divisor'] as int?) ?? 1,
      enabled: (response['enabled'] as bool?) ?? false,
      enabledFunction: (response['enabledFunction'] as bool?) ?? false,
      inversion: (response['inversion'] as bool?) ?? false,
    );
  }

  List<int> _readIntList(Object? raw) {
    if (raw is List<Object?>) {
      return raw.map((Object? item) => item as int? ?? 0).toList(growable: false);
    }
    return const <int>[];
  }

  @override
  void dispose() {
    _subscription.cancel();
    super.dispose();
  }
}
