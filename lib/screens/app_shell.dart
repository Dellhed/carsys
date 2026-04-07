import 'dart:async';
import 'dart:math';

import 'package:flutter/material.dart';
import 'package:flutter_svg/flutter_svg.dart';

import '../app_settings.dart';
import '../models/app_models.dart';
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
  final Random _random = Random();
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
  late final List<ReportBrand> _brands;
  late final List<CarBodyOption> _bodies;
  late final List<NamedOption> _companies;
  late final List<NamedOption> _experts;
  late DeviceSnapshot _deviceSnapshot;
  ReportDraft _draft = const ReportDraft();
  final List<ArchivedReport> _reports = <ArchivedReport>[];
  Timer? _connectTimer;

  @override
  void initState() {
    super.initState();
    _rangeItems = List<RangeItemData>.from(
      defaultRangeItems(AppStrings.of(widget.language)),
    );
    _measurements = <MeasurementData>[];
    _brands = _buildBrands();
    _bodies = _buildBodies();
    _companies = _buildCompanies();
    _experts = _buildExperts();
    _deviceSnapshot = const DeviceSnapshot(
      serialNumber: '#2345',
      batteryVoltage: '2.85',
      modeLabel: 'AUTO',
      turboEnabled: true,
      continuousEnabled: false,
    );
    _draft = ReportDraft(
      company: _companies.first.name,
      expert: _experts.first.name,
    );
  }

  @override
  void didUpdateWidget(covariant AppShell oldWidget) {
    super.didUpdateWidget(oldWidget);
    if (oldWidget.language != widget.language) {
      final AppStrings strings = AppStrings.of(widget.language);
      if (_rangeItems.isEmpty) {
        _rangeItems.addAll(defaultRangeItems(strings));
      } else {
        for (int index = 0; index < _rangeItems.length; index++) {
          final RangeItemData current = _rangeItems[index];
          final List<RangeItemData> defaults = defaultRangeItems(strings);
          if (index < defaults.length && current.message == defaultRangeItems(AppStrings.of(oldWidget.language))[index].message) {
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
    }
  }

  List<ReportBrand> _buildBrands() {
    return <ReportBrand>[
      const ReportBrand(
        name: 'Audi',
        models: <ReportModel>[
          ReportModel(name: 'A4', defaultBodyId: 'sedan'),
          ReportModel(name: 'A6', defaultBodyId: 'sedan'),
          ReportModel(name: 'Q5', defaultBodyId: 'suv'),
        ],
      ),
      const ReportBrand(
        name: 'BMW',
        models: <ReportModel>[
          ReportModel(name: '3 Series', defaultBodyId: 'sedan'),
          ReportModel(name: '5 Series', defaultBodyId: 'sedan'),
          ReportModel(name: 'X5', defaultBodyId: 'suv'),
        ],
      ),
      const ReportBrand(
        name: 'Kia',
        models: <ReportModel>[
          ReportModel(name: 'Rio', defaultBodyId: 'sedan'),
          ReportModel(name: 'Sportage', defaultBodyId: 'suv'),
          ReportModel(name: 'Ceed SW', defaultBodyId: 'wagon'),
        ],
      ),
      const ReportBrand(
        name: 'Toyota',
        models: <ReportModel>[
          ReportModel(name: 'Camry', defaultBodyId: 'sedan'),
          ReportModel(name: 'RAV4', defaultBodyId: 'suv'),
          ReportModel(name: 'Corolla Wagon', defaultBodyId: 'wagon'),
        ],
      ),
    ];
  }

  List<CarBodyOption> _buildBodies() {
    return const <CarBodyOption>[
      CarBodyOption(id: 'sedan', name: 'Sedan', icon: Icons.directions_car),
      CarBodyOption(id: 'suv', name: 'SUV', icon: Icons.airport_shuttle_outlined),
      CarBodyOption(id: 'wagon', name: 'Wagon', icon: Icons.local_shipping_outlined),
      CarBodyOption(id: 'hatch', name: 'Hatchback', icon: Icons.time_to_leave_outlined),
    ];
  }

  List<NamedOption> _buildCompanies() {
    return const <NamedOption>[
      NamedOption('CarSys Expert'),
      NamedOption('AutoCheck Pro'),
      NamedOption('Garage Inspect'),
    ];
  }

  List<NamedOption> _buildExperts() {
    return const <NamedOption>[
      NamedOption('Иван Петров'),
      NamedOption('Алексей Соколов'),
      NamedOption('Мария Волкова'),
    ];
  }

  String _unitLabel(AppStrings strings) {
    return _unit == AppUnit.millimeters ? strings.unitMm : strings.unitMkm;
  }

  MeasurementData _buildMeasurement(AppStrings strings, {required int index}) {
    final double valueMm = 0.110 + (_random.nextDouble() * 0.68);
    final String valueText = valueMm.toStringAsFixed(3);
    return MeasurementData(
      value: valueText,
      metalType: index.isEven ? strings.homeMetalBlackZinc : strings.homeMetalBlack,
      warning: strings.homeWarning,
      timestamp:
          '${(12 + index).toString().padLeft(2, '0')}:${(15 + index * 3).toString().padLeft(2, '0')}:12',
      date: '28.03.2026',
      itemValue: valueText,
      itemTitle: strings.homeMetalBlack,
      itemSubtitle: index.isEven
          ? strings.homeMagneticFiller
          : strings.homeMetalBlackZinc,
      inRangeMessage: strings.homeInRange,
      criticalMessage: strings.homeCritical,
    );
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
    if (_homeState != HomeScreenState.disconnected) {
      return;
    }

    setState(() {
      _homeState = HomeScreenState.connecting;
    });

    _connectTimer?.cancel();
    _connectTimer = Timer(const Duration(seconds: 2), () {
      if (!mounted) {
        return;
      }
      setState(() {
        _homeState = HomeScreenState.connected;
      });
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
    if (!_draft.isComplete) {
      return;
    }
    if (_homeState == HomeScreenState.disconnected) {
      _startConnectionFlow();
    } else if (_homeState == HomeScreenState.connecting) {
      return;
    }

    final AppStrings strings = AppStrings.of(widget.language);
    final MeasurementData measurement = _buildMeasurement(
      strings,
      index: _measurements.length + 1,
    );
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
      measurementCount: _measurements.length + 1,
      lastValueMm: double.tryParse(measurement.value) ?? 0,
      statusMessage: measurement.statusMessage,
    );

    setState(() {
      _homeState = HomeScreenState.connected;
      _measurements.insert(0, measurement);
      _reports.insert(0, report);
      _currentIndex = 0;
      _deviceSnapshot = DeviceSnapshot(
        serialNumber: _deviceSnapshot.serialNumber,
        batteryVoltage: (2.7 + _random.nextDouble() * 0.3).toStringAsFixed(2),
        modeLabel: _random.nextBool() ? 'AUTO' : 'FE',
        turboEnabled: _random.nextBool(),
        continuousEnabled: _random.nextBool(),
      );
    });

    ScaffoldMessenger.of(context).showSnackBar(
      SnackBar(content: Text(strings.reportCreatedMessage)),
    );
  }

  @override
  void dispose() {
    _connectTimer?.cancel();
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
        showStatistics: _showStatistics,
        measurement: _measurements.isNotEmpty
            ? _measurements.first
            : _buildMeasurement(strings, index: 0),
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
