import 'dart:async';

import 'package:audioplayers/audioplayers.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:flutter_svg/flutter_svg.dart';

import '../app_settings.dart';
import '../data/report_catalog.dart';
import '../models/app_models.dart';
import '../services/thickness_gauge_service.dart';
import 'archive_screen.dart';
import 'home_screen.dart';
import 'report_screen.dart';
import 'settings_screen.dart';

class AppShell extends StatefulWidget {
  const AppShell({
    super.key,
    required this.language,
    required this.theme,
    required this.onLanguageChanged,
    required this.onThemeChanged,
  });

  final AppLanguage language;
  final AppThemeVariant theme;
  final ValueChanged<AppLanguage> onLanguageChanged;
  final ValueChanged<AppThemeVariant> onThemeChanged;

  @override
  State<AppShell> createState() => _AppShellState();
}

class _AppShellState extends State<AppShell> {
  final ThicknessGaugeService _gaugeService = ThicknessGaugeService();
  final AudioPlayer _audioPlayer = AudioPlayer();
  int _currentIndex = 0;
  HomeScreenState _homeState = HomeScreenState.disconnected;
  bool _showRangeBoundaries = false;
  bool _isCreatingRange = false;
  bool _showStatistics = true;
  bool _useDeviceSettings = true;
  bool _soundNotifications = true;
  AppUnit _unit = AppUnit.millimeters;
  RangeItemData? _selectedRangeItem;
  late final List<RangeItemData> _rangeItems;
  late final List<MeasurementData> _measurements;
  List<ReportBrand> _brands = <ReportBrand>[];
  List<CarBodyOption> _bodies = <CarBodyOption>[];
  final List<NamedOption> _companies = const <NamedOption>[
    NamedOption('Expert company'),
  ];
  final List<NamedOption> _experts = const <NamedOption>[
    NamedOption('Ivan Ivanov'),
  ];
  late DeviceSnapshot _deviceSnapshot;
  ReportDraft _draft = const ReportDraft();
  final List<ArchivedReport> _reports = <ArchivedReport>[];
  int _lastHandledMeasurementSequence = 0;
  String? _lastErrorMessage;
  HomeScreenState _lastNotifiedHomeState = HomeScreenState.disconnected;
  bool _catalogLoaded = false;

  @override
  void initState() {
    super.initState();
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
    _gaugeService.addListener(_handleGaugeChanged);
    unawaited(_loadReportCatalog());
    unawaited(_gaugeService.initialize());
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
        _bodies = updatedBodies;
        if (nextBody != null) {
          _draft = _draft.copyWith(carBody: nextBody);
        }
      });
    }
  }

  Future<void> _loadReportCatalog() async {
    final ReportCatalog catalog = await ReportCatalogLoader.load(widget.language);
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

  String _unitLabel(AppStrings strings) {
    return _unit == AppUnit.millimeters ? strings.unitMm : strings.unitMkm;
  }

  bool get _displayInMillimeters => _unit == AppUnit.millimeters;

  MeasurementData _buildMeasurement(
    AppStrings strings, {
    required int microns,
    required int flags,
    required DateTime timestamp,
  }) {
    final bool isPutty = (flags & 0x04) == 0x04;
    final bool isZinc = (flags & 0x08) == 0x08;
    final bool isFe = (flags & 0x02) == 0x02;
    final bool isNfe = (flags & 0x01) == 0x01;
    return MeasurementData(
      microns: microns,
      metalType: isPutty
          ? strings.homeMagneticFiller
          : (isZinc ? strings.homeMetalBlackZinc : strings.homeMetalBlack),
      warning: strings.homeWarning,
      timestamp:
          '${timestamp.hour.toString().padLeft(2, '0')}:${timestamp.minute.toString().padLeft(2, '0')}:${timestamp.second.toString().padLeft(2, '0')}',
      date:
          '${timestamp.day.toString().padLeft(2, '0')}.${timestamp.month.toString().padLeft(2, '0')}.${timestamp.year}',
      itemTitle: isFe ? 'FE' : (isNfe ? 'NFE' : strings.homeMetalBlack),
      itemSubtitle: isPutty
          ? strings.homeMagneticFiller
          : (isZinc ? strings.homeMetalBlackZinc : strings.homeMetalBlack),
      inRangeMessage: strings.homeInRange,
      criticalMessage: strings.homeCritical,
    );
  }

  MeasurementData _placeholderMeasurement(AppStrings strings) {
    return _buildMeasurement(
      strings,
      microns: 0,
      flags: 0,
      timestamp: DateTime.now(),
    );
  }

  void _handleGaugeChanged() {
    if (!mounted) {
      return;
    }

    final AppStrings strings = AppStrings.of(widget.language);
    final HomeScreenState nextState = switch (_gaugeService.connectionState) {
      ThicknessGaugeConnectionState.connected => HomeScreenState.connected,
      ThicknessGaugeConnectionState.connecting ||
      ThicknessGaugeConnectionState.scanning => HomeScreenState.connecting,
      ThicknessGaugeConnectionState.disconnected => HomeScreenState.disconnected,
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
          _gaugeService.measurementSequence != _lastHandledMeasurementSequence) {
        _lastHandledMeasurementSequence = _gaugeService.measurementSequence;
        _measurements.insert(
          0,
          _buildMeasurement(
            strings,
            microns: _gaugeService.lastMeasurementMicrons!,
            flags: _gaugeService.lastMeasurementFlags,
            timestamp: DateTime.now(),
          ),
        );
      }
    });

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

    final String? error = _gaugeService.errorMessage;
    if (error != null && error.isNotEmpty && error != _lastErrorMessage) {
      _lastErrorMessage = error;
      ScaffoldMessenger.of(context).showSnackBar(
        SnackBar(content: Text(error)),
      );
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
    unawaited(_gaugeService.connect());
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
      _draft = _draft.copyWith(
        brand: brand.name,
        clearModel: true,
        clearBody: true,
      ).copyWith(carBody: defaultBody);
    });
  }

  void _selectModel(ReportModel model) {
    final CarBodyOption defaultBody = _bodies.firstWhere(
      (CarBodyOption item) => item.id == model.defaultBodyId,
      orElse: () => _bodies.first,
    );
    setState(() {
      _draft = _draft.copyWith(
        model: model.name,
        carBody: defaultBody,
      );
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
    if (!_catalogLoaded || !_draft.isComplete) {
      return;
    }
    if (_homeState == HomeScreenState.disconnected) {
      _startConnectionFlow();
      return;
    } else if (_homeState == HomeScreenState.connecting) {
      return;
    }

    final AppStrings strings = AppStrings.of(widget.language);
    if (_measurements.isEmpty) {
      ScaffoldMessenger.of(context).showSnackBar(
        SnackBar(content: Text(strings.homeNoMeasurementsHint)),
      );
      return;
    }

    final MeasurementData measurement = _measurements.first;
    final int reportId = _reports.length + 1;
    final ArchivedReport report = ArchivedReport(
      id: reportId,
      title: '${strings.reportTitle} ${_draft.brand} ${_draft.model}',
      brand: _draft.brand!,
      model: _draft.model!,
      carBody: _draft.carBody!.name,
      company: _draft.company!,
      expert: _draft.expert!,
      createdAt: DateTime.now(),
      measurementCount: _measurements.length,
      lastValueMm: measurement.microns / 1000,
      statusMessage: measurement.statusMessage,
    );

    setState(() {
      _reports.insert(0, report);
      _currentIndex = 0;
    });

    ScaffoldMessenger.of(context).showSnackBar(
      SnackBar(content: Text(strings.reportCreatedMessage)),
    );
  }

  @override
  void dispose() {
    _gaugeService.removeListener(_handleGaugeChanged);
    _audioPlayer.dispose();
    _gaugeService.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);
    final AppStrings strings = AppStrings.of(widget.language);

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
      ReportScreen(
        language: widget.language,
        draft: _draft,
        brands: _brands,
        bodies: _bodies,
        companies: _companies,
        experts: _experts,
        isConnected: _homeState == HomeScreenState.connected,
        isCatalogLoading: !_catalogLoaded,
        onBrandChanged: _selectBrand,
        onModelChanged: _selectModel,
        onBodyChanged: _selectBody,
        onCompanyChanged: _selectCompany,
        onExpertChanged: _selectExpert,
        onStartPressed: _startReportMeasurement,
      ),
      ArchiveScreen(
        language: widget.language,
        reports: _reports,
      ),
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
              language: widget.language,
              theme: widget.theme,
              unit: _unit,
              showStatistics: _showStatistics,
              useDeviceSettings: _useDeviceSettings,
              soundNotifications: _soundNotifications,
              onLanguageChanged: widget.onLanguageChanged,
              onThemeChanged: widget.onThemeChanged,
              onUnitChanged: (AppUnit unit) {
                setState(() {
                  _unit = unit;
                });
              },
              onShowStatisticsChanged: (bool value) {
                setState(() {
                  _showStatistics = value;
                });
              },
              onUseDeviceSettingsChanged: (bool value) {
                setState(() {
                  _useDeviceSettings = value;
                });
              },
              onSoundNotificationsChanged: (bool value) {
                setState(() {
                  _soundNotifications = value;
                });
              },
              onRangeTap: _openRangeBoundaries,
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
