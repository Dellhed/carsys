import 'dart:async';

import 'package:flutter/foundation.dart';
import 'package:flutter/services.dart';

enum ThicknessGaugeConnectionState {
  disconnected,
  scanning,
  connecting,
  connected,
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
    await _methods.invokeMethod<void>('connect');
  }

  Future<void> disconnect() async {
    await _methods.invokeMethod<void>('disconnect');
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
  }

  @override
  void dispose() {
    _subscription.cancel();
    super.dispose();
  }
}
