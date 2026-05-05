import 'dart:async';

import 'package:audioplayers/audioplayers.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:flutter_svg/flutter_svg.dart';
import 'package:shared_preferences/shared_preferences.dart';

import '../app_settings.dart';
import '../data/report_body_templates.dart';
import '../data/report_catalog.dart';
import '../models/app_models.dart';
import '../services/report_archive_storage_service.dart';
import '../services/thickness_gauge_service.dart';
import 'archive_screen.dart';
import 'home_screen.dart';
import 'report_detail_screen.dart';
import 'report_measurement_screen.dart';
import 'report_screen.dart';
import 'settings_screen.dart';
import 'settings_tools_screen.dart';

class AppShell extends StatefulWidget {
  const AppShell({
    super.key,
    required this.prefs,
    required this.language,
    required this.theme,
    required this.onLanguageChanged,
    required this.onThemeChanged,
  });

  final SharedPreferences prefs;
  final AppLanguage language;
  final AppThemeVariant theme;
  final ValueChanged<AppLanguage> onLanguageChanged;
  final ValueChanged<AppThemeVariant> onThemeChanged;

  @override
  State<AppShell> createState() => _AppShellState();
}

class _AppShellState extends State<AppShell> with WidgetsBindingObserver {
  static const String _animationSpeedKey = 'report_animation_speed';
  static const String _unitKey = 'app_unit';
  final ThicknessGaugeService _gaugeService = ThicknessGaugeService();
  final AudioPlayer _audioPlayer = AudioPlayer();
  int _currentIndex = 0;
  HomeScreenState _homeState = HomeScreenState.disconnected;
  bool _showRangeBoundaries = false;
  bool _isCreatingRange = false;
  final bool _showStatistics = true;
  bool _keepScreenOnWhenConnected = true;
  bool _soundNotifications = true;
  int _animationSpeed = 3;
  AppUnit _unit = AppUnit.millimeters;
  RangeItemData? _selectedRangeItem;
  late final List<RangeItemData> _rangeItems;
  late final List<MeasurementData> _measurements;
  List<ReportBrand> _brands = <ReportBrand>[];
  List<CarBodyOption> _bodies = <CarBodyOption>[];
  List<ReportBodyTemplate> _bodyTemplates = <ReportBodyTemplate>[];
  final List<NamedOption> _companies = <NamedOption>[
    NamedOption('Expert company'),
  ];
  final List<NamedOption> _experts = <NamedOption>[NamedOption('Ivan Ivanov')];
  final List<String> _debugLog = <String>[];
  late DeviceSnapshot _deviceSnapshot;
  ReportDraft _draft = const ReportDraft();
  final List<ArchivedReport> _reports = <ArchivedReport>[];
  ActiveReportSession? _activeSession;
  ArchivedReport? _selectedArchivedReport;
  int _lastHandledMeasurementSequence = 0;
  int _lastHandledErrorSequence = 0;
  HomeScreenState _lastNotifiedHomeState = HomeScreenState.disconnected;
  bool _catalogLoaded = false;
  bool _bodyTemplatesLoaded = false;
  bool _shouldReconnectGauge = false;
  bool _gaugeWasConnectedBeforeBackground = false;
  bool _gaugeNotFoundDialogVisible = false;
  bool _permissionsDialogVisible = false;
  Timer? _resumeReconnectTimer;

  @override
  void initState() {
    super.initState();
    WidgetsBinding.instance.addObserver(this);
    _rangeItems = List<RangeItemData>.from(
      defaultRangeItems(AppStrings.of(widget.language)),
    );
    _measurements = <MeasurementData>[];
    _bodies = ReportCatalogLoader.buildCarBodyOptions(widget.language);
    _deviceSnapshot = const DeviceSnapshot(
      serialNumber: '--',
      batteryVoltage: '--',
      modeLabel: 'AUTO',
      turboEnabled: false,
      continuousEnabled: false,
    );
    _draft = ReportDraft(
      company: _companies.first.name,
      expert: _experts.first.name,
    );
    _animationSpeed = widget.prefs.getInt(_animationSpeedKey) ?? 3;
    _unit = _loadUnit();
    _gaugeService.addListener(_handleGaugeChanged);
    unawaited(_loadArchivedReports());
    unawaited(_loadReportCatalog());
    unawaited(_loadReportBodyTemplates());
    unawaited(_gaugeService.initialize());
    unawaited(_syncKeepScreenOn());
  }

  @override
  void didChangeAppLifecycleState(AppLifecycleState state) {
    super.didChangeAppLifecycleState(state);
    switch (state) {
      case AppLifecycleState.resumed:
        _restoreGaugeConnectionIfNeeded();
        break;
      case AppLifecycleState.inactive:
      case AppLifecycleState.hidden:
      case AppLifecycleState.paused:
        _gaugeWasConnectedBeforeBackground =
            _homeState == HomeScreenState.connected ||
            _homeState == HomeScreenState.connecting;
        break;
      case AppLifecycleState.detached:
        break;
    }
  }

  @override
  void didUpdateWidget(covariant AppShell oldWidget) {
    super.didUpdateWidget(oldWidget);
    if (oldWidget.language != widget.language) {
      final AppStrings strings = AppStrings.of(widget.language);
      final String? selectedBodyId = _draft.carBody?.id;
      final List<CarBodyOption> updatedBodies =
          ReportCatalogLoader.buildCarBodyOptions(widget.language);
      if (_rangeItems.isEmpty) {
        _rangeItems.addAll(defaultRangeItems(strings));
      } else {
        for (int index = 0; index < _rangeItems.length; index++) {
          final RangeItemData current = _rangeItems[index];
          final List<RangeItemData> defaults = defaultRangeItems(strings);
          if (index < defaults.length &&
              current.message ==
                  defaultRangeItems(
                    AppStrings.of(oldWidget.language),
                  )[index].message) {
            _rangeItems[index] = RangeItemData(
              start: current.start,
              end: current.end,
              message: defaults[index].message,
              color: current.color,
              enabled: current.enabled,
            );
          }
        }
      }
      final CarBodyOption? nextBody = selectedBodyId == null
          ? null
          : updatedBodies.cast<CarBodyOption?>().firstWhere(
              (CarBodyOption? item) => item?.id == selectedBodyId,
              orElse: () => null,
            );
      setState(() {
        for (int index = 0; index < _measurements.length; index++) {
          _measurements[index] = _localizedMeasurement(
            _measurements[index],
            strings,
          );
        }
        _bodies = updatedBodies;
        if (nextBody != null) {
          _draft = _draft.copyWith(carBody: nextBody);
        }
      });
      unawaited(_loadReportCatalog());
      unawaited(_loadReportBodyTemplates());
    }
  }

  Future<void> _loadReportCatalog() async {
    final ReportCatalog catalog = await ReportCatalogLoader.load(
      widget.language,
    );
    if (!mounted) {
      return;
    }

    final String? selectedBodyId = _draft.carBody?.id;
    final CarBodyOption? nextBody = selectedBodyId == null
        ? null
        : catalog.bodies.cast<CarBodyOption?>().firstWhere(
            (CarBodyOption? item) => item?.id == selectedBodyId,
            orElse: () => null,
          );

    setState(() {
      _brands = catalog.brands;
      _bodies = catalog.bodies;
      _catalogLoaded = true;
      if (nextBody != null) {
        _draft = _draft.copyWith(carBody: nextBody);
      }
    });
  }

  Future<void> _loadReportBodyTemplates() async {
    final List<ReportBodyTemplate> templates =
        await ReportBodyTemplateLoader.load(widget.language);
    if (!mounted) {
      return;
    }
    setState(() {
      _bodyTemplates = templates;
      _bodyTemplatesLoaded = true;
    });
  }

  Future<void> _loadArchivedReports() async {
    final List<ArchivedReport> stored =
        await ReportArchiveStorageService.loadReports();
    if (!mounted) {
      return;
    }
    setState(() {
      _reports
        ..clear()
        ..addAll(stored);
    });
  }

  Future<void> _persistReports() async {
    await ReportArchiveStorageService.saveReports(_reports);
  }

  String _unitLabel(AppStrings strings) {
    return _unit == AppUnit.millimeters ? strings.unitMm : strings.unitMkm;
  }

  bool get _displayInMillimeters => _unit == AppUnit.millimeters;
  bool get _reportAssetsLoaded => _catalogLoaded && _bodyTemplatesLoaded;

  AppUnit _loadUnit() {
    return switch (widget.prefs.getString(_unitKey)) {
      'microns' => AppUnit.microns,
      _ => AppUnit.millimeters,
    };
  }

  Future<void> _setUnit(AppUnit unit) async {
    setState(() {
      _unit = unit;
    });
    await widget.prefs.setString(
      _unitKey,
      unit == AppUnit.microns ? 'microns' : 'millimeters',
    );
  }

  MeasurementData _buildMeasurement(
    AppStrings strings, {
    required int microns,
    required int flags,
    required DateTime timestamp,
    String modeLabel = 'AUTO',
  }) {
    final bool isPutty = (flags & 0x04) == 0x04;
    final bool isZinc = (flags & 0x08) == 0x08;
    final RangeItemData? range = _matchingRangeItem(microns);
    final Color statusBackgroundColor =
        range?.color ?? _legacyStatusColor(microns);
    final String statusMessage = range?.message.isNotEmpty == true
        ? range!.message
        : _legacyStatusMessage(strings, microns);
    final String metalType = _baseMaterialLabel(
      strings,
      flags,
      modeLabel: modeLabel,
    );
    final String itemSubtitle = _extendedMaterialLabel(
      strings,
      isPutty: isPutty,
      isZinc: isZinc,
      fallback: metalType,
    );
    return MeasurementData(
      microns: microns,
      flags: flags,
      modeLabel: modeLabel,
      metalType: metalType,
      timestamp:
          '${timestamp.hour.toString().padLeft(2, '0')}:${timestamp.minute.toString().padLeft(2, '0')}:${timestamp.second.toString().padLeft(2, '0')}',
      date:
          '${timestamp.day.toString().padLeft(2, '0')}.${timestamp.month.toString().padLeft(2, '0')}.${timestamp.year}',
      itemTitle: _baseMaterialCode(flags, modeLabel: modeLabel),
      itemSubtitle: itemSubtitle,
      statusMessage: statusMessage,
      statusBackgroundColor: statusBackgroundColor,
      statusForegroundColor: _foregroundForStatusColor(statusBackgroundColor),
    );
  }

  MeasurementData _localizedMeasurement(
    MeasurementData data,
    AppStrings strings,
  ) {
    final bool isPutty = (data.flags & 0x04) == 0x04;
    final bool isZinc = (data.flags & 0x08) == 0x08;
    final RangeItemData? range = _matchingRangeItem(data.microns);
    final Color statusBackgroundColor =
        range?.color ?? _legacyStatusColor(data.microns);
    final String metalType = _baseMaterialLabel(
      strings,
      data.flags,
      modeLabel: data.modeLabel,
    );

    return data.copyWith(
      metalType: metalType,
      itemTitle: _baseMaterialCode(data.flags, modeLabel: data.modeLabel),
      itemSubtitle: _extendedMaterialLabel(
        strings,
        isPutty: isPutty,
        isZinc: isZinc,
        fallback: metalType,
      ),
      statusMessage: range?.message.isNotEmpty == true
          ? range!.message
          : _legacyStatusMessage(strings, data.microns),
      statusBackgroundColor: statusBackgroundColor,
      statusForegroundColor: _foregroundForStatusColor(statusBackgroundColor),
    );
  }

  String _baseMaterialCode(int flags, {String modeLabel = 'AUTO'}) {
    final bool isFe = (flags & 0x02) == 0x02;
    final bool isNfe = (flags & 0x01) == 0x01;
    if (isFe || modeLabel == 'FE') {
      return 'FE';
    }
    if (isNfe || modeLabel == 'NFE') {
      return 'NFE';
    }
    return '--';
  }

  String _baseMaterialLabel(
    AppStrings strings,
    int flags, {
    String modeLabel = 'AUTO',
  }) {
    return switch (_baseMaterialCode(flags, modeLabel: modeLabel)) {
      'FE' => strings.homeMetalBlack,
      'NFE' => strings.homeMetalColor,
      _ => strings.homeMetalType,
    };
  }

  String _extendedMaterialLabel(
    AppStrings strings, {
    required bool isPutty,
    required bool isZinc,
    required String fallback,
  }) {
    if (isPutty) {
      return strings.homeMagneticFiller;
    }
    if (isZinc) {
      return strings.homeMetalBlackZinc;
    }
    return fallback;
  }

  RangeItemData? _matchingRangeItem(int microns) {
    final List<RangeItemData> enabledItems =
        _rangeItems
            .where((RangeItemData item) => item.enabled)
            .toList(growable: false)
          ..sort(
            (RangeItemData a, RangeItemData b) => a.start.compareTo(b.start),
          );
    for (final RangeItemData item in enabledItems) {
      if (microns >= item.start && microns <= item.end) {
        return item;
      }
    }
    return null;
  }

  String _legacyStatusMessage(AppStrings strings, int microns) {
    if (microns <= 180) {
      return strings.homeInRange;
    }
    if (microns <= 500) {
      return strings.homeWarning;
    }
    return strings.homeCritical;
  }

  Color _legacyStatusColor(int microns) {
    if (microns <= 180) {
      return const Color(0xFF1EDC2D);
    }
    if (microns <= 500) {
      return const Color(0xFFFFD200);
    }
    return const Color(0xFFFF0000);
  }

  Color _foregroundForStatusColor(Color backgroundColor) {
    return backgroundColor.computeLuminance() < 0.5
        ? Colors.white
        : const Color(0xFF111111);
  }

  MeasurementData _placeholderMeasurement(AppStrings strings) {
    return _buildMeasurement(
      strings,
      microns: 0,
      flags: 0,
      timestamp: DateTime.now(),
    );
  }

  void _appendDebugLog(String message) {
    final DateTime now = DateTime.now();
    final String line =
        '[${now.hour.toString().padLeft(2, '0')}:${now.minute.toString().padLeft(2, '0')}:${now.second.toString().padLeft(2, '0')}] $message';
    _debugLog.insert(0, line);
    if (_debugLog.length > 300) {
      _debugLog.removeRange(300, _debugLog.length);
    }
  }

  void _handleGaugeChanged() {
    if (!mounted) {
      return;
    }

    final AppStrings strings = AppStrings.of(widget.language);
    final HomeScreenState previousState = _homeState;
    bool hasNewMeasurement = false;
    final HomeScreenState nextState = switch (_gaugeService.connectionState) {
      ThicknessGaugeConnectionState.connected => HomeScreenState.connected,
      ThicknessGaugeConnectionState.connecting ||
      ThicknessGaugeConnectionState.scanning => HomeScreenState.connecting,
      ThicknessGaugeConnectionState.disconnected =>
        HomeScreenState.disconnected,
    };

    setState(() {
      _homeState = nextState;
      _deviceSnapshot = DeviceSnapshot(
        serialNumber: _gaugeService.serialNumber.isEmpty
            ? '--'
            : _gaugeService.serialNumber,
        batteryVoltage: _gaugeService.batteryVoltage.isEmpty
            ? '--'
            : _gaugeService.batteryVoltage,
        modeLabel: _gaugeService.modeLabel,
        turboEnabled: _gaugeService.turboEnabled,
        continuousEnabled: _gaugeService.continuousEnabled,
      );

      if (_gaugeService.lastMeasurementMicrons != null &&
          _gaugeService.measurementSequence !=
              _lastHandledMeasurementSequence) {
        hasNewMeasurement = true;
        _lastHandledMeasurementSequence = _gaugeService.measurementSequence;
        _measurements.insert(
          0,
          _buildMeasurement(
            strings,
            microns: _gaugeService.lastMeasurementMicrons!,
            flags: _gaugeService.lastMeasurementFlags,
            timestamp: DateTime.now(),
            modeLabel: _gaugeService.modeLabel,
          ),
        );
      }
    });

    if (hasNewMeasurement &&
        _activeSession != null &&
        _activeSession!.selectedPartId != null &&
        _activeSession!.selectedPointId != null) {
      _captureSessionMeasurement();
    }

    if (_soundNotifications) {
      if (_lastNotifiedHomeState != HomeScreenState.connected &&
          nextState == HomeScreenState.connected) {
        unawaited(_playConnectSound());
      } else if (_lastNotifiedHomeState == HomeScreenState.connected &&
          nextState == HomeScreenState.disconnected) {
        unawaited(_playDisconnectSound());
      }
    }
    _lastNotifiedHomeState = nextState;

    if (previousState != nextState) {
      _appendDebugLog('connection_state=${nextState.name}');
    }

    final String? error = _gaugeService.errorMessage;
    if (error != null &&
        error.isNotEmpty &&
        _gaugeService.errorSequence != _lastHandledErrorSequence) {
      _lastHandledErrorSequence = _gaugeService.errorSequence;
      _appendDebugLog('error=$error');
      if (_gaugeService.errorCode == 'device_not_found') {
        unawaited(_showGaugeNotFoundDialog());
      } else if (_gaugeService.errorCode == 'permissions_denied') {
        unawaited(_showPermissionsRequiredDialog());
      } else {
        ScaffoldMessenger.of(
          context,
        ).showSnackBar(SnackBar(content: Text(error)));
      }
    }
    unawaited(_syncKeepScreenOn());
  }

  Future<void> _showGaugeNotFoundDialog() async {
    if (_gaugeNotFoundDialogVisible || !mounted) {
      return;
    }
    _gaugeNotFoundDialogVisible = true;
    final AppStrings strings = AppStrings.of(widget.language);
    await showDialog<void>(
      context: context,
      builder: (BuildContext context) {
        return AlertDialog(
          content: Text(strings.gaugeNotFound),
          actions: <Widget>[
            TextButton(
              onPressed: () => Navigator.of(context).pop(),
              child: Text(strings.ok),
            ),
          ],
        );
      },
    );
    _gaugeNotFoundDialogVisible = false;
  }

  Future<void> _showPermissionsRequiredDialog() async {
    if (_permissionsDialogVisible || !mounted) {
      return;
    }
    _permissionsDialogVisible = true;
    final AppStrings strings = AppStrings.of(widget.language);
    await showDialog<void>(
      context: context,
      builder: (BuildContext context) {
        return AlertDialog(
          title: Text(strings.permissionsRequiredTitle),
          content: Text(strings.permissionsRequiredMessage),
          actions: <Widget>[
            TextButton(
              onPressed: () => Navigator.of(context).pop(),
              child: Text(strings.cancel),
            ),
            TextButton(
              onPressed: () {
                Navigator.of(context).pop();
                unawaited(_gaugeService.openAppSettings());
              },
              child: Text(strings.openSettings),
            ),
          ],
        );
      },
    );
    _permissionsDialogVisible = false;
  }

  Future<void> _syncKeepScreenOn() async {
    try {
      await _gaugeService.setKeepScreenOn(
        _keepScreenOnWhenConnected && _gaugeService.isConnected,
      );
    } on MissingPluginException {
      // Ignore platforms without a native implementation.
    } on PlatformException {
      // Ignore optional UX failures from the native layer.
    }
  }

  Future<void> _playConnectSound() async {
    try {
      await _audioPlayer.stop();
      await _audioPlayer.play(AssetSource('sounds/pda.mp3'));
    } catch (_) {
      SystemSound.play(SystemSoundType.alert);
    }
  }

  Future<void> _playDisconnectSound() async {
    try {
      await _audioPlayer.stop();
      await _audioPlayer.play(AssetSource('sounds/pda.mp3'));
    } catch (_) {
      SystemSound.play(SystemSoundType.click);
    }
  }

  void _deleteMeasurement(int index) {
    if (index < 0 || index >= _measurements.length) {
      return;
    }
    setState(() {
      _measurements.removeAt(index);
    });
  }

  void _startConnectionFlow() {
    if (_homeState == HomeScreenState.connecting) {
      return;
    }
    _shouldReconnectGauge = true;
    unawaited(_gaugeService.connect());
  }

  void _restoreGaugeConnectionIfNeeded() {
    if (!_shouldReconnectGauge || !_gaugeWasConnectedBeforeBackground) {
      return;
    }
    if (_homeState != HomeScreenState.disconnected) {
      return;
    }
    _resumeReconnectTimer?.cancel();
    _resumeReconnectTimer = Timer(const Duration(milliseconds: 500), () {
      if (!mounted || _homeState != HomeScreenState.disconnected) {
        return;
      }
      _appendDebugLog('reconnect_after_resume');
      unawaited(_gaugeService.connect());
    });
  }

  void _openRangeBoundaries() {
    setState(() {
      _currentIndex = 3;
      _showRangeBoundaries = true;
      _isCreatingRange = false;
      _selectedRangeItem = null;
    });
  }

  void _closeRangeBoundaries() {
    setState(() {
      _isCreatingRange = false;
      _selectedRangeItem = null;
      _showRangeBoundaries = false;
    });
  }

  void _openRangeEditor(RangeItemData item) {
    setState(() {
      _currentIndex = 3;
      _showRangeBoundaries = true;
      _isCreatingRange = false;
      _selectedRangeItem = item;
    });
  }

  void _openCreateRangeEditor() {
    setState(() {
      _currentIndex = 3;
      _showRangeBoundaries = true;
      _isCreatingRange = true;
      _selectedRangeItem = const RangeItemData(
        start: 0,
        end: 69,
        message: '',
        color: Color(0xFF5A98FF),
      );
    });
  }

  void _saveRangeItem(RangeItemData updatedItem) {
    setState(() {
      if (_isCreatingRange) {
        _rangeItems.add(updatedItem);
      } else {
        final int index = _rangeItems.indexOf(_selectedRangeItem!);
        if (index == -1) {
          return;
        }
        _rangeItems[index] = updatedItem;
      }
      _selectedRangeItem = updatedItem;
      _isCreatingRange = false;
    });
  }

  void _deleteRangeItem() {
    final int index = _rangeItems.indexOf(_selectedRangeItem!);
    if (index == -1) {
      return;
    }

    setState(() {
      _rangeItems.removeAt(index);
      _isCreatingRange = false;
      _selectedRangeItem = null;
    });
  }

  void _closeRangeEditor() {
    setState(() {
      _isCreatingRange = false;
      _selectedRangeItem = null;
    });
  }

  void _selectBrand(ReportBrand brand) {
    if (brand.models.isEmpty) {
      setState(() {
        _draft = _draft.copyWith(
          brand: brand.name,
          clearModel: true,
          clearBody: true,
        );
      });
      return;
    }

    final CarBodyOption defaultBody = _bodies.firstWhere(
      (CarBodyOption item) => item.id == brand.models.first.defaultBodyId,
      orElse: () => _bodies.first,
    );
    setState(() {
      _draft = _draft
          .copyWith(brand: brand.name, clearModel: true, clearBody: true)
          .copyWith(carBody: defaultBody);
    });
  }

  void _selectModel(ReportModel model) {
    final CarBodyOption defaultBody = _bodies.firstWhere(
      (CarBodyOption item) => item.id == model.defaultBodyId,
      orElse: () => _bodies.first,
    );
    setState(() {
      _draft = _draft.copyWith(model: model.name, carBody: defaultBody);
    });
  }

  void _selectBody(CarBodyOption body) {
    setState(() {
      _draft = _draft.copyWith(carBody: body);
    });
  }

  void _selectCompany(NamedOption company) {
    setState(() {
      _draft = _draft.copyWith(company: company.name);
    });
  }

  void _selectExpert(NamedOption expert) {
    setState(() {
      _draft = _draft.copyWith(expert: expert.name);
    });
  }

  void _startReportMeasurement() {
    if (!_reportAssetsLoaded || !_draft.isComplete) {
      return;
    }
    if (_homeState == HomeScreenState.disconnected) {
      _startConnectionFlow();
      return;
    } else if (_homeState == HomeScreenState.connecting) {
      return;
    }

    final ReportBodyTemplate? template = ReportBodyTemplateLoader.findByBodyId(
      _bodyTemplates,
      _draft.carBody!.id,
    );
    if (template == null || template.parts.isEmpty) {
      return;
    }

    final int reportId = _nextReportId();
    final String title =
        '${AppStrings.of(widget.language).reportTitle} ${_draft.brand} ${_draft.model}';
    final ReportPartTemplate firstPart = template.parts.first;
    final String? firstPointId = firstPart.points.isEmpty
        ? null
        : firstPart.points.first.id;
    setState(() {
      _activeSession = ActiveReportSession(
        id: reportId,
        draft: _draft,
        template: template,
        metadata: ReportMetadata(
          reportName: title,
          deviceName: 'DPM',
          deviceSerial: _deviceSnapshot.serialNumber,
        ),
        createdAt: DateTime.now(),
        measurements: const <ReportMeasurementRecord>[],
        selectedPartId: firstPart.id,
        selectedPointId: firstPointId,
      );
      _currentIndex = 1;
    });
    _appendDebugLog('report_session_started id=$reportId');
  }

  void _selectSessionPart(String partId) {
    final ActiveReportSession? session = _activeSession;
    if (session == null) {
      return;
    }
    final ReportPartTemplate part = session.template.parts.firstWhere(
      (ReportPartTemplate item) => item.id == partId,
      orElse: () => session.template.parts.first,
    );
    final ReportPointTemplate? nextPoint = part.points
        .cast<ReportPointTemplate?>()
        .firstWhere(
          (ReportPointTemplate? item) =>
              item != null &&
              !session.measurements.any(
                (ReportMeasurementRecord record) => record.pointId == item.id,
              ),
          orElse: () => part.points.isEmpty ? null : part.points.first,
        );
    setState(() {
      _activeSession = session.copyWith(
        selectedPartId: part.id,
        selectedPointId: nextPoint?.id,
      );
    });
  }

  void _selectSessionPoint(String pointId) {
    final ActiveReportSession? session = _activeSession;
    if (session == null) {
      return;
    }
    setState(() {
      _activeSession = session.copyWith(selectedPointId: pointId);
    });
  }

  void _captureSessionMeasurement({String note = ''}) {
    final ActiveReportSession? session = _activeSession;
    final AppStrings strings = AppStrings.of(widget.language);
    if (session == null ||
        session.selectedPartId == null ||
        session.selectedPointId == null) {
      return;
    }
    if (_gaugeService.lastMeasurementMicrons == null) {
      ScaffoldMessenger.of(
        context,
      ).showSnackBar(SnackBar(content: Text(strings.homeNoMeasurementsHint)));
      return;
    }
    final ReportPartTemplate part = session.template.parts.firstWhere(
      (ReportPartTemplate item) => item.id == session.selectedPartId,
    );
    final ReportPointTemplate point = part.points.firstWhere(
      (ReportPointTemplate item) => item.id == session.selectedPointId,
    );
    final MeasurementData live = _buildMeasurement(
      strings,
      microns: _gaugeService.lastMeasurementMicrons!,
      flags: _gaugeService.lastMeasurementFlags,
      timestamp: DateTime.now(),
      modeLabel: _gaugeService.modeLabel,
    );
    final ReportMeasurementRecord record = ReportMeasurementRecord(
      partId: part.id,
      partLabel: part.label,
      pointId: point.id,
      pointNumber: point.number,
      valueMicrons: live.microns,
      flags: _gaugeService.lastMeasurementFlags,
      metalType: live.metalType,
      statusMessage: live.statusMessage,
      colorHex: _colorToHex(live.statusBackgroundColor),
      measuredAt: DateTime.now(),
      note: note,
    );
    final List<ReportMeasurementRecord> updated =
        List<ReportMeasurementRecord>.from(session.measurements);
    final int existingIndex = updated.indexWhere(
      (ReportMeasurementRecord item) => item.pointId == point.id,
    );
    if (existingIndex >= 0) {
      updated[existingIndex] = record;
    } else {
      updated.add(record);
    }
    final List<ReportPointTemplate> remaining = part.points
        .where(
          (ReportPointTemplate item) => !updated.any(
            (ReportMeasurementRecord record) => record.pointId == item.id,
          ),
        )
        .toList(growable: false);
    String nextPartId = part.id;
    String nextPointId = point.id;
    if (remaining.isNotEmpty) {
      nextPointId = remaining.first.id;
    } else {
      final _SessionSelection? nextSelection = _findNextSessionSelection(
        session: session,
        updatedMeasurements: updated,
        currentPartId: part.id,
      );
      if (nextSelection != null) {
        nextPartId = nextSelection.partId;
        nextPointId = nextSelection.pointId;
      }
    }
    setState(() {
      _activeSession = session.copyWith(
        measurements: updated,
        selectedPartId: nextPartId,
        selectedPointId: nextPointId,
      );
    });
    _appendDebugLog(
      'point_saved ${part.id}/${point.id} value=${record.valueMicrons}',
    );
  }

  _SessionSelection? _findNextSessionSelection({
    required ActiveReportSession session,
    required List<ReportMeasurementRecord> updatedMeasurements,
    required String currentPartId,
  }) {
    final List<ReportPartTemplate> parts = session.template.parts;
    final int currentPartIndex = parts.indexWhere(
      (ReportPartTemplate item) => item.id == currentPartId,
    );
    if (currentPartIndex < 0) {
      return null;
    }
    for (int index = currentPartIndex + 1; index < parts.length; index++) {
      final ReportPartTemplate candidate = parts[index];
      final ReportPointTemplate? nextPoint = candidate.points
          .cast<ReportPointTemplate?>()
          .firstWhere(
            (ReportPointTemplate? item) =>
                item != null &&
                !updatedMeasurements.any(
                  (ReportMeasurementRecord record) => record.pointId == item.id,
                ),
            orElse: () => null,
          );
      if (nextPoint != null) {
        return _SessionSelection(partId: candidate.id, pointId: nextPoint.id);
      }
    }
    return null;
  }

  void _finishSession() {
    final ActiveReportSession? session = _activeSession;
    if (session == null) {
      return;
    }
    final NamedOption? company = _companies.cast<NamedOption?>().firstWhere(
          (NamedOption? item) => item?.name == session.draft.company,
          orElse: () => null,
        );
    final NamedOption? expert = _experts.cast<NamedOption?>().firstWhere(
          (NamedOption? item) => item?.name == session.draft.expert,
          orElse: () => null,
        );
    final ArchivedReport report = ArchivedReport(
      id: session.id,
      title: session.metadata.reportName ?? 'Report ${session.id}',
      brand: session.draft.brand ?? '--',
      model: session.draft.model ?? '--',
      carBody: session.draft.carBody?.name ?? '--',
      company: session.draft.company ?? '--',
      expert: session.draft.expert ?? '--',
      companyLogoPath: company?.imagePath,
      expertPhotoPath: expert?.imagePath,
      createdAt: session.createdAt,
      metadata: session.metadata.copyWith(
        deviceSerial: _deviceSnapshot.serialNumber,
      ),
      template: session.template,
      measurements: session.measurements,
    );
    setState(() {
      _reports.insert(0, report);
      _selectedArchivedReport = report;
      _activeSession = null;
      _currentIndex = 2;
    });
    unawaited(_persistReports());
    _appendDebugLog('report_finished id=${report.id}');
  }

  Future<void> _captureWithNoteDialog() async {
    final AppStrings strings = AppStrings.of(widget.language);
    if (_gaugeService.lastMeasurementMicrons == null) {
      ScaffoldMessenger.of(
        context,
      ).showSnackBar(SnackBar(content: Text(strings.homeNoMeasurementsHint)));
      return;
    }
    final int microns = _gaugeService.lastMeasurementMicrons!;
    final String valueDisplay = _displayInMillimeters
        ? '${(microns / 1000).toStringAsFixed(3)} ${strings.unitMm}'
        : '$microns ${strings.unitMkm}';
    final String metalLabel = _buildMeasurement(
      strings,
      microns: microns,
      flags: _gaugeService.lastMeasurementFlags,
      timestamp: DateTime.now(),
      modeLabel: _gaugeService.modeLabel,
    ).statusMessage;
    final String? note = await _showNoteDialog(
      valueDisplay,
      metalLabel,
      strings,
    );
    if (note == null) {
      return;
    }
    _captureSessionMeasurement(note: note);
  }

  Future<String?> _showNoteDialog(
    String valueLabel,
    String statusMessage,
    AppStrings strings,
  ) async {
    final TextEditingController ctrl = TextEditingController();
    String? resultNote;
    await showDialog<void>(
      context: context,
      builder: (BuildContext ctx) {
        return AlertDialog(
          title: Text(strings.reportNoteLabel),
          content: Column(
            mainAxisSize: MainAxisSize.min,
            crossAxisAlignment: CrossAxisAlignment.start,
            children: <Widget>[
              Text(
                valueLabel,
                style: const TextStyle(
                  fontSize: 22,
                  fontWeight: FontWeight.bold,
                ),
              ),
              const SizedBox(height: 4),
              Text(statusMessage, style: const TextStyle(fontSize: 13)),
              const SizedBox(height: 14),
              TextField(
                controller: ctrl,
                decoration: InputDecoration(
                  hintText: strings.reportNoteHint,
                  border: const OutlineInputBorder(),
                ),
                maxLines: 2,
                textCapitalization: TextCapitalization.sentences,
              ),
            ],
          ),
          actions: <Widget>[
            TextButton(
              onPressed: () {
                resultNote = null;
                Navigator.pop(ctx);
              },
              child: Text(strings.cancel),
            ),
            ElevatedButton(
              onPressed: () {
                resultNote = ctrl.text;
                Navigator.pop(ctx);
              },
              child: Text(strings.save),
            ),
          ],
        );
      },
    );
    ctrl.dispose();
    return resultNote;
  }

  void _discardActiveSession() {
    setState(() {
      _activeSession = null;
    });
  }

  void _deleteReport(int reportId) {
    setState(() {
      _reports.removeWhere((ArchivedReport r) => r.id == reportId);
      _selectedArchivedReport = null;
    });
    unawaited(_persistReports());
  }

  void _updateReport(ArchivedReport updated) {
    setState(() {
      final int index = _reports.indexWhere(
        (ArchivedReport r) => r.id == updated.id,
      );
      if (index >= 0) {
        _reports[index] = updated;
        _selectedArchivedReport = updated;
      }
    });
    unawaited(_persistReports());
  }

  void _openArchivedReport(ArchivedReport report) {
    setState(() {
      _selectedArchivedReport = report;
      _currentIndex = 2;
    });
  }

  void _closeArchivedReport() {
    setState(() {
      _selectedArchivedReport = null;
    });
  }

  Future<void> _openManual() async {
    await _gaugeService.openUrl('https://car-sys.com/ru/android-app-ru/');
  }

  Future<void> _openSupportLink() async {
    await _gaugeService.openUrl('https://car-sys.com/ru/garantia/');
  }

  Future<void> _openBuyGaugeLink() async {
    await _gaugeService.openUrl('https://car-sys.com/ru/');
  }

  Future<void> _setAnimationSpeed(int value) async {
    setState(() {
      _animationSpeed = value.clamp(1, 5);
    });
    await widget.prefs.setInt(_animationSpeedKey, _animationSpeed);
  }

  Duration get _reportAnimationDuration => switch (_animationSpeed) {
    1 => const Duration(milliseconds: 320),
    2 => const Duration(milliseconds: 260),
    3 => const Duration(milliseconds: 200),
    4 => const Duration(milliseconds: 160),
    _ => const Duration(milliseconds: 120),
  };

  Future<void> _openReportSettingsTools() async {
    final ReportSettingsEditResult? result = await Navigator.of(context)
        .push<ReportSettingsEditResult>(
          MaterialPageRoute<ReportSettingsEditResult>(
            builder: (BuildContext context) => ReportSettingsToolsScreen(
              language: widget.language,
              brands: _brands,
              companies: _companies,
              experts: _experts,
              bodies: _bodies,
              bodyTemplates: _bodyTemplates,
            ),
          ),
        );
    if (!mounted || result == null) {
      return;
    }

    ReportDraft nextDraft = _draft;
    if (result.resetSelections) {
      nextDraft = const ReportDraft();
    } else {
      final ReportBrand? selectedBrand = result.brands
          .cast<ReportBrand?>()
          .firstWhere(
            (ReportBrand? item) => item?.name == nextDraft.brand,
            orElse: () => null,
          );
      if (selectedBrand == null) {
        nextDraft = nextDraft.copyWith(
          clearBrand: true,
          clearModel: true,
          clearBody: true,
        );
      } else {
        final bool hasModel = selectedBrand.models.any(
          (ReportModel item) => item.name == nextDraft.model,
        );
        if (!hasModel) {
          nextDraft = nextDraft.copyWith(clearModel: true, clearBody: true);
        }
      }

      final bool hasCompany = result.companies.any(
        (NamedOption item) => item.name == nextDraft.company,
      );
      if (!hasCompany) {
        nextDraft = nextDraft.copyWith(
          company: result.companies.isEmpty
              ? null
              : result.companies.first.name,
          clearCompany: result.companies.isEmpty,
        );
      }

      final bool hasExpert = result.experts.any(
        (NamedOption item) => item.name == nextDraft.expert,
      );
      if (!hasExpert) {
        nextDraft = nextDraft.copyWith(
          expert: result.experts.isEmpty ? null : result.experts.first.name,
          clearExpert: result.experts.isEmpty,
        );
      }
    }

    setState(() {
      _brands = result.brands;
      _companies
        ..clear()
        ..addAll(result.companies);
      _experts
        ..clear()
        ..addAll(result.experts);
      _draft = nextDraft;
    });
    _appendDebugLog('open_report_settings');
  }

  Future<void> _pushSettingsTool(Widget screen, String debugLabel) async {
    await Navigator.of(context).push<void>(
      MaterialPageRoute<void>(builder: (BuildContext context) => screen),
    );
    _appendDebugLog(debugLabel);
  }

  void _clearDebugLog() {
    setState(() {
      _debugLog.clear();
    });
  }

  String _colorToHex(Color color) {
    final String rgb = color
        .toARGB32()
        .toRadixString(16)
        .padLeft(8, '0')
        .substring(2)
        .toUpperCase();
    return '#$rgb';
  }

  int _nextReportId() {
    if (_reports.isEmpty) {
      return 1;
    }
    final int maxId = _reports
        .map((ArchivedReport report) => report.id)
        .reduce((int a, int b) => a > b ? a : b);
    return maxId + 1;
  }

  ReportMeasurementRecord? _selectedSessionRecord(ActiveReportSession session) {
    final String? pointId = session.selectedPointId;
    if (pointId == null) {
      return null;
    }
    return session.measurements.cast<ReportMeasurementRecord?>().firstWhere(
      (ReportMeasurementRecord? item) => item?.pointId == pointId,
      orElse: () => null,
    );
  }

  String _selectedPointLabel(ActiveReportSession session) {
    final String? pointId = session.selectedPointId;
    if (pointId == null) {
      return '#';
    }
    for (final ReportPartTemplate part in session.template.parts) {
      final ReportPointTemplate? point = part.points
          .cast<ReportPointTemplate?>()
          .firstWhere(
            (ReportPointTemplate? item) => item?.id == pointId,
            orElse: () => null,
          );
      if (point != null) {
        return '#${point.number}';
      }
    }
    return '#';
  }

  String _formatSessionValue(
    AppStrings strings,
    ReportMeasurementRecord? selectedRecord,
    MeasurementData? liveMeasurement,
  ) {
    if (selectedRecord != null) {
      if (_displayInMillimeters) {
        return '${selectedRecord.valueMm.toStringAsFixed(3)} ${strings.unitMm}';
      }
      return '${selectedRecord.valueMicrons} ${strings.unitMkm}';
    }
    if (liveMeasurement == null) {
      return '--';
    }
    return '${liveMeasurement.formatValue(_displayInMillimeters)} ${_unitLabel(strings)}';
  }

  String _formatSessionTime(ReportMeasurementRecord? selectedRecord) {
    final DateTime? time = selectedRecord?.measuredAt;
    if (time == null) {
      return '--:--';
    }
    return '${time.hour.toString().padLeft(2, '0')}:${time.minute.toString().padLeft(2, '0')}';
  }

  @override
  void dispose() {
    WidgetsBinding.instance.removeObserver(this);
    _resumeReconnectTimer?.cancel();
    _gaugeService.removeListener(_handleGaugeChanged);
    unawaited(_gaugeService.setKeepScreenOn(false));
    _audioPlayer.dispose();
    _gaugeService.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);
    final AppStrings strings = AppStrings.of(widget.language);
    final MeasurementData? liveMeasurement = _measurements.isEmpty
        ? null
        : _measurements.first;
    final ReportMeasurementRecord? selectedRecord = _activeSession == null
        ? null
        : _selectedSessionRecord(_activeSession!);

    final Widget reportTab = _activeSession == null
        ? ReportScreen(
            language: widget.language,
            draft: _draft,
            brands: _brands,
            bodies: _bodies,
            companies: _companies,
            experts: _experts,
            isConnected: _homeState == HomeScreenState.connected,
            isCatalogLoading: !_reportAssetsLoaded,
            onBrandChanged: _selectBrand,
            onModelChanged: _selectModel,
            onBodyChanged: _selectBody,
            onCompanyChanged: _selectCompany,
            onExpertChanged: _selectExpert,
            onStartPressed: _startReportMeasurement,
          )
        : ReportMeasurementScreen(
            animationDuration: _reportAnimationDuration,
            language: widget.language,
            theme: widget.theme,
            session: _activeSession!,
            isConnected: _homeState == HomeScreenState.connected,
            hasLiveMeasurement:
                selectedRecord != null || liveMeasurement != null,
            pointLabel: _selectedPointLabel(_activeSession!),
            displayTimeLabel: _formatSessionTime(selectedRecord),
            liveValueLabel: _formatSessionValue(
              strings,
              selectedRecord,
              liveMeasurement,
            ),
            liveStatusMessage:
                selectedRecord?.statusMessage ??
                liveMeasurement?.statusMessage ??
                strings.homeNoMeasurements,
            onPartSelected: _selectSessionPart,
            onPointSelected: _selectSessionPoint,
            onCapturePressed: () => unawaited(_captureWithNoteDialog()),
            onFinishPressed: _finishSession,
            onBackPressed: _discardActiveSession,
          );

    final Widget archiveTab = _selectedArchivedReport == null
        ? ArchiveScreen(
            language: widget.language,
            reports: _reports,
            onReportTap: _openArchivedReport,
          )
        : ReportDetailScreen(
            language: widget.language,
            report: _selectedArchivedReport!,
            onBackPressed: _closeArchivedReport,
            onDeletePressed: () => _deleteReport(_selectedArchivedReport!.id),
            onUpdateReport: _updateReport,
          );

    final List<Widget> screens = <Widget>[
      HomeScreen(
        state: _homeState,
        language: widget.language,
        unitLabel: _unitLabel(strings),
        displayInMillimeters: _displayInMillimeters,
        showStatistics: _showStatistics,
        deviceSnapshot: _deviceSnapshot,
        measurement: _measurements.isNotEmpty
            ? _measurements.first
            : _placeholderMeasurement(strings),
        measurements: _measurements,
        onConnectPressed: _startConnectionFlow,
        onDeleteMeasurement: _deleteMeasurement,
      ),
      reportTab,
      archiveTab,
      _showRangeBoundaries
          ? _selectedRangeItem != null
                ? RangeEditorFormScreen(
                    language: widget.language,
                    data: _selectedRangeItem!,
                    isCreating: _isCreatingRange,
                    onBack: _closeRangeEditor,
                    onSave: _saveRangeItem,
                    onDelete: _deleteRangeItem,
                    onSaved: _closeRangeEditor,
                  )
                : RangeBoundariesListScreen(
                    language: widget.language,
                    items: _rangeItems,
                    onBack: _closeRangeBoundaries,
                    onAddTap: _openCreateRangeEditor,
                    onRangeTap: _openRangeEditor,
                  )
          : SettingsScreen(
              animationSpeed: _animationSpeed,
              language: widget.language,
              theme: widget.theme,
              unit: _unit,
              keepScreenOnWhenConnected: _keepScreenOnWhenConnected,
              soundNotifications: _soundNotifications,
              onLanguageChanged: widget.onLanguageChanged,
              onThemeChanged: widget.onThemeChanged,
              onUnitChanged: (AppUnit unit) {
                unawaited(_setUnit(unit));
              },
              onKeepScreenOnWhenConnectedChanged: (bool value) {
                setState(() {
                  _keepScreenOnWhenConnected = value;
                });
                unawaited(_syncKeepScreenOn());
              },
              onSoundNotificationsChanged: (bool value) {
                setState(() {
                  _soundNotifications = value;
                });
              },
              onAnimationSpeedChanged: (int value) {
                unawaited(_setAnimationSpeed(value));
              },
              onReportTemplateTap: () {
                unawaited(_openReportSettingsTools());
              },
              onManualTap: _openManual,
              onRangeTap: _openRangeBoundaries,
              onBuyGaugeTap: () {
                unawaited(_openBuyGaugeLink());
              },
              onThicknessTableTap: () {
                _pushSettingsTool(
                  ThicknessTableScreen(language: widget.language),
                  'open_thickness_table',
                );
              },
              onZincDetectorTap: () {
                _pushSettingsTool(
                  DetectorSettingsScreen(
                    language: widget.language,
                    service: _gaugeService,
                    kind: DetectorKind.galvanized,
                  ),
                  'open_galvanization_detector',
                );
              },
              onMagneticDetectorTap: () {
                _pushSettingsTool(
                  DetectorSettingsScreen(
                    language: widget.language,
                    service: _gaugeService,
                    kind: DetectorKind.magneticPutty,
                  ),
                  'open_magnetic_detector',
                );
              },
              onHintsTap: () {
                _pushSettingsTool(
                  MeasurementRulesScreen(language: widget.language),
                  'open_measurement_rules',
                );
              },
              onGaugeInfoTap: () {
                _pushSettingsTool(
                  GaugeInfoScreen(
                    language: widget.language,
                    service: _gaugeService,
                  ),
                  'open_gauge_info',
                );
              },
              onAppInfoTap: () {
                _pushSettingsTool(
                  AppInfoScreen(
                    language: widget.language,
                    service: _gaugeService,
                  ),
                  'open_app_info',
                );
              },
              onSupportTap: () {
                _pushSettingsTool(
                  SupportScreen(
                    language: widget.language,
                    onOpenManual: _openManual,
                    onOpenSupport: _openSupportLink,
                  ),
                  'open_support',
                );
              },
              onDebugTap: () {
                _pushSettingsTool(
                  DebugInfoScreen(
                    language: widget.language,
                    logs: _debugLog,
                    onClear: _clearDebugLog,
                  ),
                  'open_debug',
                );
              },
            ),
    ];

    return Scaffold(
      backgroundColor: theme.colorScheme.surface,
      body: IndexedStack(index: _currentIndex, children: screens),
      bottomNavigationBar: Container(
        decoration: BoxDecoration(
          color: theme.colorScheme.surface,
          border: Border(top: BorderSide(color: theme.dividerColor, width: 1)),
        ),
        child: Theme(
          data: theme.copyWith(
            splashColor: Colors.transparent,
            highlightColor: Colors.transparent,
            splashFactory: NoSplash.splashFactory,
          ),
          child: BottomNavigationBar(
            currentIndex: _currentIndex,
            onTap: (int index) {
              setState(() {
                _currentIndex = index;
                if (index != 3) {
                  _isCreatingRange = false;
                  _selectedRangeItem = null;
                  _showRangeBoundaries = false;
                }
                if (index != 2) {
                  _selectedArchivedReport = null;
                }
              });
            },
            type: BottomNavigationBarType.fixed,
            backgroundColor: theme.colorScheme.surface,
            elevation: 0,
            iconSize: 28,
            selectedItemColor: theme.colorScheme.onSurface,
            unselectedItemColor:
                theme.bottomNavigationBarTheme.unselectedItemColor,
            selectedFontSize: 11,
            unselectedFontSize: 11,
            selectedLabelStyle: const TextStyle(
              fontSize: 11,
              fontWeight: FontWeight.w700,
            ),
            unselectedLabelStyle: const TextStyle(
              fontSize: 11,
              fontWeight: FontWeight.w500,
            ),
            items: <BottomNavigationBarItem>[
              BottomNavigationBarItem(
                icon: const _AssetNavIcon(
                  assetPath: 'assets/icons/home.svg',
                  selected: false,
                ),
                activeIcon: const _AssetNavIcon(
                  assetPath: 'assets/icons/home.svg',
                  selected: true,
                ),
                label: strings.navHome,
              ),
              BottomNavigationBarItem(
                icon: const _MaterialNavIcon(
                  icon: Icons.directions_car_outlined,
                  selected: false,
                ),
                activeIcon: const _MaterialNavIcon(
                  icon: Icons.directions_car_outlined,
                  selected: true,
                ),
                label: strings.navReport,
              ),
              BottomNavigationBarItem(
                icon: const _AssetNavIcon(
                  assetPath: 'assets/icons/archive.svg',
                  selected: false,
                ),
                activeIcon: const _AssetNavIcon(
                  assetPath: 'assets/icons/archive.svg',
                  selected: true,
                ),
                label: strings.navArchive,
              ),
              BottomNavigationBarItem(
                icon: const _AssetNavIcon(
                  assetPath: 'assets/icons/settings.svg',
                  selected: false,
                ),
                activeIcon: const _AssetNavIcon(
                  assetPath: 'assets/icons/settings.svg',
                  selected: true,
                ),
                label: strings.navSettings,
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class _AssetNavIcon extends StatelessWidget {
  const _AssetNavIcon({required this.assetPath, required this.selected});

  final String assetPath;
  final bool selected;

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);

    return Padding(
      padding: const EdgeInsets.only(top: 8, bottom: 4),
      child: SvgPicture.asset(
        assetPath,
        width: 24,
        height: 24,
        colorFilter: ColorFilter.mode(
          selected
              ? theme.colorScheme.onSurface
              : theme.bottomNavigationBarTheme.unselectedItemColor ??
                    const Color(0xFFA7B2BE),
          BlendMode.srcIn,
        ),
      ),
    );
  }
}

class _MaterialNavIcon extends StatelessWidget {
  const _MaterialNavIcon({required this.icon, required this.selected});

  final IconData icon;
  final bool selected;

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);

    return Padding(
      padding: const EdgeInsets.only(top: 8, bottom: 4),
      child: Icon(
        icon,
        size: 24,
        color: selected
            ? theme.colorScheme.onSurface
            : theme.bottomNavigationBarTheme.unselectedItemColor ??
                  const Color(0xFFA7B2BE),
      ),
    );
  }
}

class _SessionSelection {
  const _SessionSelection({required this.partId, required this.pointId});

  final String partId;
  final String pointId;
}
