import 'package:flutter/material.dart';

import '../app_settings.dart';

class RangeItemData {
  const RangeItemData({
    required this.start,
    required this.end,
    required this.message,
    required this.color,
    this.enabled = true,
  });

  final int start;
  final int end;
  final String message;
  final Color color;
  final bool enabled;

  String rangeLabel(AppStrings strings) {
    return strings.isEnglish ? '$start to $end mkm' : 'от $start до $end мкм';
  }
}

class SettingsScreen extends StatefulWidget {
  const SettingsScreen({
    super.key,
    required this.animationSpeed,
    required this.language,
    required this.theme,
    required this.unit,
    required this.keepScreenOnWhenConnected,
    required this.soundNotifications,
    required this.onLanguageChanged,
    required this.onThemeChanged,
    required this.onUnitChanged,
    required this.onKeepScreenOnWhenConnectedChanged,
    required this.onSoundNotificationsChanged,
    this.onReportTemplateTap,
    this.onManualTap,
    this.onRangeTap,
    this.onAnimationSpeedChanged,
    this.onBuyGaugeTap,
    this.onThicknessTableTap,
    this.onZincDetectorTap,
    this.onMagneticDetectorTap,
    this.onHintsTap,
    this.onGaugeInfoTap,
    this.onAppInfoTap,
    this.onSupportTap,
    this.onDebugTap,
  });

  final int animationSpeed;
  final AppLanguage language;
  final AppThemeVariant theme;
  final AppUnit unit;
  final bool keepScreenOnWhenConnected;
  final bool soundNotifications;
  final ValueChanged<AppLanguage> onLanguageChanged;
  final ValueChanged<AppThemeVariant> onThemeChanged;
  final ValueChanged<AppUnit> onUnitChanged;
  final ValueChanged<bool> onKeepScreenOnWhenConnectedChanged;
  final ValueChanged<bool> onSoundNotificationsChanged;
  final VoidCallback? onReportTemplateTap;
  final VoidCallback? onManualTap;
  final VoidCallback? onRangeTap;
  final ValueChanged<int>? onAnimationSpeedChanged;
  final VoidCallback? onBuyGaugeTap;
  final VoidCallback? onThicknessTableTap;
  final VoidCallback? onZincDetectorTap;
  final VoidCallback? onMagneticDetectorTap;
  final VoidCallback? onHintsTap;
  final VoidCallback? onGaugeInfoTap;
  final VoidCallback? onAppInfoTap;
  final VoidCallback? onSupportTap;
  final VoidCallback? onDebugTap;

  @override
  State<SettingsScreen> createState() => _SettingsScreenState();
}

class _SettingsScreenState extends State<SettingsScreen> {
  Future<void> _showAnimationSpeedDialog(AppStrings strings) async {
    int draftValue = widget.animationSpeed.clamp(1, 5);
    final int? result = await showDialog<int>(
      context: context,
      builder: (BuildContext context) {
        return StatefulBuilder(
          builder: (BuildContext context, void Function(void Function()) setModalState) {
            return AlertDialog(
              title: Text(strings.settingsAnimationSpeed),
              content: Column(
                mainAxisSize: MainAxisSize.min,
                children: <Widget>[
                  Text(
                    '${draftValue}X',
                    style: Theme.of(context).textTheme.headlineSmall,
                  ),
                  const SizedBox(height: 12),
                  Slider(
                    min: 1,
                    max: 5,
                    divisions: 4,
                    value: draftValue.toDouble(),
                    label: '${draftValue}X',
                    onChanged: (double value) {
                      setModalState(() {
                        draftValue = value.round();
                      });
                    },
                  ),
                ],
              ),
              actions: <Widget>[
                TextButton(
                  onPressed: () => Navigator.of(context).pop(),
                  child: Text(strings.cancel),
                ),
                FilledButton(
                  onPressed: () => Navigator.of(context).pop(draftValue),
                  child: Text(strings.save),
                ),
              ],
            );
          },
        );
      },
    );
    if (result != null) {
      widget.onAnimationSpeedChanged?.call(result);
    }
  }

  Future<void> _showChoiceSheet({
    required String title,
    required List<String> options,
    required String selectedValue,
    required ValueChanged<String> onSelected,
  }) async {
    final String? value = await showModalBottomSheet<String>(
      context: context,
      backgroundColor: Colors.transparent,
      builder: (BuildContext context) {
        return _SelectionBottomSheet(
          title: title,
          options: options,
          selectedValue: selectedValue,
        );
      },
    );

    if (value != null) {
      onSelected(value);
    }
  }

  @override
  Widget build(BuildContext context) {
    final AppStrings strings = AppStrings.of(widget.language);
    final ThemeData theme = Theme.of(context);
    final bool isDark = widget.theme == AppThemeVariant.dark;
    final String languageValue = widget.language == AppLanguage.english
        ? strings.languageEnglish
        : strings.languageRussian;
    final String themeValue =
        widget.theme == AppThemeVariant.dark ? strings.themeDark : strings.themeLight;
    final String unitValue =
        widget.unit == AppUnit.millimeters ? strings.unitMm : strings.unitMkm;

    return SafeArea(
      bottom: false,
      child: ColoredBox(
        color: theme.colorScheme.surface,
        child: ListView(
          padding: const EdgeInsets.fromLTRB(8, 8, 8, 24),
          children: <Widget>[
            _SettingsHeader(title: strings.settingsTitle, isDark: isDark),
            const SizedBox(height: 10),
            _TopCardsRow(
              leftTitle: strings.settingsReportTemplateCard,
              rightTitle: strings.settingsManualCard,
              isDark: isDark,
              onLeftTap: widget.onReportTemplateTap,
              onRightTap: widget.onManualTap,
            ),
            const SizedBox(height: 8),
            _SettingsValueTile(
              title: strings.settingsLanguage,
              value: languageValue,
              isDark: isDark,
              onTap: () {
                _showChoiceSheet(
                  title: strings.settingsLanguageTitle,
                  options: <String>[strings.languageRussian, strings.languageEnglish],
                  selectedValue: languageValue,
                  onSelected: (String value) {
                    widget.onLanguageChanged(
                      value == strings.languageEnglish
                          ? AppLanguage.english
                          : AppLanguage.russian,
                    );
                  },
                );
              },
            ),
            _SettingsValueTile(
              title: strings.settingsTheme,
              value: themeValue,
              isDark: isDark,
              onTap: () {
                _showChoiceSheet(
                  title: strings.settingsThemeTitle,
                  options: <String>[strings.themeLight, strings.themeDark],
                  selectedValue: themeValue,
                  onSelected: (String value) {
                    widget.onThemeChanged(
                      value == strings.themeDark
                          ? AppThemeVariant.dark
                          : AppThemeVariant.light,
                    );
                  },
                );
              },
            ),
            _SettingsSwitchTile(
              title: strings.settingsKeepScreenOn,
              value: widget.keepScreenOnWhenConnected,
              isDark: isDark,
              onChanged: widget.onKeepScreenOnWhenConnectedChanged,
            ),
            _SettingsSwitchTile(
              title: strings.settingsSound,
              value: widget.soundNotifications,
              isDark: isDark,
              onChanged: widget.onSoundNotificationsChanged,
            ),
            const SizedBox(height: 18),
            _SettingsValueTile(
              title: strings.settingsUnits,
              value: unitValue,
              isDark: isDark,
              onTap: () {
                _showChoiceSheet(
                  title: strings.settingsUnitsTitle,
                  options: <String>[strings.unitMm, strings.unitMkm],
                  selectedValue: unitValue,
                  onSelected: (String value) {
                    widget.onUnitChanged(
                      value == strings.unitMkm
                          ? AppUnit.microns
                          : AppUnit.millimeters,
                    );
                  },
                );
              },
            ),
            _SettingsValueTile(
              title: strings.settingsAnimationSpeed,
              value: '${widget.animationSpeed}X',
              isDark: isDark,
              onTap: widget.onAnimationSpeedChanged == null
                  ? null
                  : () => _showAnimationSpeedDialog(strings),
            ),
            _SettingsArrowTile(
              title: strings.settingsThicknessTable,
              isDark: isDark,
              onTap: widget.onThicknessTableTap,
            ),
            _SettingsArrowTile(
              title: strings.settingsBuyGauge,
              isDark: isDark,
              onTap: widget.onBuyGaugeTap,
            ),
            _SettingsValueTile(
              title: strings.settingsRangeLimits,
              value: strings.settingsConfigure,
              isDark: isDark,
              onTap: widget.onRangeTap,
            ),
            _SettingsArrowTile(
              title: strings.settingsHints,
              isDark: isDark,
              onTap: widget.onHintsTap,
            ),
            _SettingsArrowTile(
              title: strings.settingsGaugeInfo,
              isDark: isDark,
              onTap: widget.onGaugeInfoTap,
            ),
            _SettingsArrowTile(
              title: strings.settingsAppInfo,
              isDark: isDark,
              onTap: widget.onAppInfoTap,
            ),
            _SettingsArrowTile(
              title: strings.settingsSupport,
              isDark: isDark,
              onTap: widget.onSupportTap,
            ),
            _SettingsArrowTile(
              title: strings.settingsDebug,
              isDark: isDark,
              onTap: widget.onDebugTap,
            ),
          ],
        ),
      ),
    );
  }
}

List<RangeItemData> defaultRangeItems(AppStrings strings) => <RangeItemData>[
      RangeItemData(
        start: 0,
        end: 69,
        message: strings.rangeTooThin,
        color: const Color(0xFF5A98FF),
      ),
      RangeItemData(
        start: 70,
        end: 165,
        message: strings.rangeOriginal,
        color: const Color(0xFF14E400),
      ),
      RangeItemData(
        start: 166,
        end: 300,
        message: strings.rangeSecondLayer,
        color: const Color(0xFFFFD400),
      ),
      RangeItemData(
        start: 301,
        end: 500,
        message: strings.rangeThinFiller,
        color: const Color(0xFFFF7B13),
      ),
      RangeItemData(
        start: 500,
        end: 2000,
        message: strings.rangeThickFiller,
        color: const Color(0xFFFF0000),
      ),
      RangeItemData(
        start: 2000,
        end: 3500,
        message: strings.rangeVeryThickFiller,
        color: const Color(0xFF8E1AFF),
      ),
    ];

class RangeBoundariesScreen extends StatelessWidget {
  const RangeBoundariesScreen({
    super.key,
    this.onBack,
    this.onRangeTap,
  });

  final VoidCallback? onBack;
  final ValueChanged<RangeItemData>? onRangeTap;

  @override
  Widget build(BuildContext context) {

    return SafeArea(
      bottom: false,
      child: ColoredBox(
        color: Colors.white,
        child: Column(
          children: <Widget>[
            Padding(
              padding: const EdgeInsets.fromLTRB(4, 10, 8, 0),
              child: Row(
                children: <Widget>[
                  IconButton(
                    onPressed: onBack,
                    icon: const Icon(Icons.arrow_back, color: Color(0xFF2F2A2A)),
                  ),
                  Expanded(
                    child: Text(
                      'ГРАНИЦЫ ДИАПАЗОНОВ',
                      textAlign: TextAlign.center,
                      style: TextStyle(
                        color: Color(0xFF3A3232),
                        fontSize: 18,
                        fontWeight: FontWeight.w800,
                        letterSpacing: 0.5,
                      ),
                    ),
                  ),
                  IconButton(
                    onPressed: () {},
                    icon: const Icon(Icons.add, color: Color(0xFF2F2A2A)),
                  ),
                ],
              ),
            ),
            const Padding(
              padding: EdgeInsets.fromLTRB(24, 4, 24, 0),
              child: Text(
                'Настройте границы, присвойте им цвета и текст\nсообщений',
                textAlign: TextAlign.center,
                style: TextStyle(
                  color: Color(0xFF9A979A),
                  fontSize: 14,
                  height: 1.2,
                  fontWeight: FontWeight.w600,
                ),
              ),
            ),
            const SizedBox(height: 10),
            Expanded(
              child: ListView(
                padding: const EdgeInsets.fromLTRB(6, 0, 6, 20),
                children: const <Widget>[
                  _RangeTile(
                    color: Color(0xFF5A98FF),
                    range: 'от 0 до 69 мкм',
                    description: 'Слишком тонкий слой краски',
                  ),
                  _RangeTile(
                    color: Color(0xFF14E400),
                    range: 'от 70 до 165 мкм',
                    description: 'Оригинальный слой краски',
                  ),
                  _RangeTile(
                    color: Color(0xFFFFD400),
                    range: 'от 166 до 300 мкм',
                    description: 'Второй слой краски',
                  ),
                  _RangeTile(
                    color: Color(0xFFFF7B13),
                    range: 'от 301 до 500 мкм',
                    description: 'Тонкий слой шпатлевки',
                  ),
                  _RangeTile(
                    color: Color(0xFFFF0000),
                    range: 'от 500 до 2000 мкм',
                    description: 'Толстый слой шпатлевки',
                  ),
                  _RangeTile(
                    color: Color(0xFF8E1AFF),
                    range: 'от 2000 до 3500 мкм',
                    description: 'Слишком толстый слой шпатлевки',
                  ),
                  SizedBox(height: 24),
                  _AddButton(title: 'ДОБАВИТЬ'),
                ],
              ),
            ),
          ],
        ),
      ),
    );
  }
}

class RangeBoundariesListScreen extends StatelessWidget {
  const RangeBoundariesListScreen({
    super.key,
    required this.language,
    required this.items,
    this.onBack,
    this.onAddTap,
    this.onRangeTap,
  });

  final AppLanguage language;
  final List<RangeItemData> items;
  final VoidCallback? onBack;
  final VoidCallback? onAddTap;
  final ValueChanged<RangeItemData>? onRangeTap;

  @override
  Widget build(BuildContext context) {
    final AppStrings strings = AppStrings.of(language);
    final ThemeData theme = Theme.of(context);
    final bool isDark = theme.brightness == Brightness.dark;
    final Color titleColor =
        isDark ? const Color(0xFFF5F7FA) : const Color(0xFF3A3232);
    final Color subtitleColor =
        isDark ? const Color(0xFF96A0AD) : const Color(0xFF9A979A);

    return SafeArea(
      bottom: false,
      child: ColoredBox(
        color: theme.colorScheme.surface,
        child: Column(
          children: <Widget>[
            Padding(
              padding: const EdgeInsets.fromLTRB(4, 10, 8, 0),
              child: Row(
                children: <Widget>[
                  IconButton(
                    onPressed: onBack,
                    icon: Icon(Icons.arrow_back, color: titleColor),
                  ),
                  Expanded(
                    child: Text(
                      strings.rangeListTitle,
                      textAlign: TextAlign.center,
                      style: TextStyle(
                        color: titleColor,
                        fontSize: 18,
                        fontWeight: FontWeight.w800,
                        letterSpacing: 0.5,
                      ),
                    ),
                  ),
                  const SizedBox(width: 48),
                ],
              ),
            ),
            Padding(
              padding: EdgeInsets.fromLTRB(24, 4, 24, 0),
              child: Text(
                strings.rangeListInfo,
                textAlign: TextAlign.center,
                style: TextStyle(
                  color: subtitleColor,
                  fontSize: 14,
                  height: 1.2,
                  fontWeight: FontWeight.w600,
                ),
              ),
            ),
            const SizedBox(height: 10),
            Expanded(
              child: ListView(
                padding: const EdgeInsets.fromLTRB(6, 0, 6, 20),
                children: <Widget>[
                  for (final RangeItemData item in items)
                    _RangeEditorLaunchTile(
                      language: language,
                      isDark: isDark,
                      data: item,
                      onTap: onRangeTap == null ? null : () => onRangeTap!(item),
                    ),
                  const SizedBox(height: 24),
                  _AddButton(
                    title: strings.add,
                    isDark: isDark,
                    onPressed: onAddTap,
                  ),
                ],
              ),
            ),
          ],
        ),
      ),
    );
  }
}


class RangeEditorFormScreen extends StatefulWidget {
  const RangeEditorFormScreen({
    super.key,
    required this.language,
    required this.data,
    this.isCreating = false,
    this.onBack,
    this.onSave,
    this.onDelete,
    this.onSaved,
  });

  final AppLanguage language;
  final RangeItemData data;
  final bool isCreating;
  final VoidCallback? onBack;
  final ValueChanged<RangeItemData>? onSave;
  final VoidCallback? onDelete;
  final VoidCallback? onSaved;

  @override
  State<RangeEditorFormScreen> createState() => _RangeEditorFormScreenState();
}

class _RangeEditorFormScreenState extends State<RangeEditorFormScreen> {
  late final TextEditingController _startController;
  late final TextEditingController _endController;
  late final TextEditingController _messageController;
  late Color _selectedColor;
  late bool _enabled;

  @override
  void initState() {
    super.initState();
    _startController = TextEditingController(text: '${widget.data.start}');
    _endController = TextEditingController(text: '${widget.data.end}');
    _messageController = TextEditingController(text: widget.data.message);
    _selectedColor = widget.data.color;
    _enabled = widget.data.enabled;
  }

  @override
  void dispose() {
    _startController.dispose();
    _endController.dispose();
    _messageController.dispose();
    super.dispose();
  }

  Future<void> _pickColor() async {
    final AppStrings strings = AppStrings.of(widget.language);
    final Color initialColor = _selectedColor;
    final Color? pickedColor = await showDialog<Color>(
      context: context,
      barrierColor: Colors.black.withAlpha(120),
      builder: (BuildContext context) {
        HSVColor hsvColor = HSVColor.fromColor(_selectedColor);

        return StatefulBuilder(
          builder: (BuildContext context, StateSetter setDialogState) {
            final Color previewColor = hsvColor.toColor();

            return Dialog(
              backgroundColor: Colors.transparent,
              insetPadding: const EdgeInsets.symmetric(horizontal: 28),
              child: Container(
                padding: const EdgeInsets.fromLTRB(18, 12, 18, 18),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(2),
                ),
                child: Column(
                  mainAxisSize: MainAxisSize.min,
                  children: <Widget>[
                    Row(
                      crossAxisAlignment: CrossAxisAlignment.start,
                      children: <Widget>[
                        Expanded(
                          child: SizedBox(
                            height: 250,
                            child: _ColorSpectrumSquare(
                              hue: hsvColor.hue,
                              saturation: hsvColor.saturation,
                              value: hsvColor.value,
                              onChanged: (double saturation, double value) {
                                setDialogState(() {
                                  hsvColor = hsvColor.withSaturation(saturation).withValue(value);
                                });
                              },
                            ),
                          ),
                        ),
                        const SizedBox(width: 10),
                        SizedBox(
                          width: 30,
                          height: 250,
                          child: _HueSliderBar(
                            hue: hsvColor.hue,
                            onChanged: (double hue) {
                              setDialogState(() {
                                hsvColor = hsvColor.withHue(hue);
                              });
                            },
                          ),
                        ),
                      ],
                    ),
                    const SizedBox(height: 12),
                    Row(
                      mainAxisAlignment: MainAxisAlignment.center,
                      children: <Widget>[
                        _ColorPreviewBox(color: initialColor),
                        const Padding(
                          padding: EdgeInsets.symmetric(horizontal: 14),
                          child: Icon(
                            Icons.arrow_forward,
                            color: Color(0xFF8C8C8C),
                            size: 28,
                          ),
                        ),
                        _ColorPreviewBox(color: previewColor),
                      ],
                    ),
                    const SizedBox(height: 18),
                    Row(
                      mainAxisAlignment: MainAxisAlignment.end,
                      children: <Widget>[
                        TextButton(
                          onPressed: () => Navigator.of(context).pop(),
                          child: Text(
                            strings.cancel,
                            style: const TextStyle(
                              color: Color(0xFF7A6FA6),
                              fontSize: 17,
                              fontWeight: FontWeight.w500,
                            ),
                          ),
                        ),
                        const SizedBox(width: 8),
                        TextButton(
                          onPressed: () => Navigator.of(context).pop(previewColor),
                          child: Text(
                            strings.ok,
                            style: const TextStyle(
                              color: Color(0xFF7A6FA6),
                              fontSize: 17,
                              fontWeight: FontWeight.w500,
                            ),
                          ),
                        ),
                      ],
                    ),
                  ],
                ),
              ),
            );
          },
        );
      },
    );

    if (pickedColor != null) {
      setState(() {
        _selectedColor = pickedColor;
      });
    }
  }

  void _save() {
    final int start = int.tryParse(_startController.text.trim()) ?? widget.data.start;
    final int end = int.tryParse(_endController.text.trim()) ?? widget.data.end;
    final String message = _messageController.text.trim().isEmpty
        ? widget.data.message
        : _messageController.text.trim();

    widget.onSave?.call(
      RangeItemData(
        start: start,
        end: end,
        message: message,
        color: _selectedColor,
        enabled: _enabled,
      ),
    );
    widget.onSaved?.call();
  }

  @override
  Widget build(BuildContext context) {
    final AppStrings strings = AppStrings.of(widget.language);
    final ThemeData theme = Theme.of(context);
    final bool isDark = theme.brightness == Brightness.dark;
    final Color titleColor =
        isDark ? const Color(0xFFF5F7FA) : const Color(0xFF3A3232);
    final Color subtitleColor =
        isDark ? const Color(0xFF96A0AD) : const Color(0xFF9A979A);
    final String editorTitle =
        widget.isCreating ? strings.rangeCreateTitle : strings.rangeEditTitle;
    return SafeArea(
      bottom: false,
      child: ColoredBox(
        color: theme.colorScheme.surface,
        child: Column(
          children: <Widget>[
            Padding(
              padding: const EdgeInsets.fromLTRB(4, 10, 8, 0),
              child: Row(
                children: <Widget>[
                  IconButton(
                    onPressed: widget.onBack,
                    icon: Icon(Icons.arrow_back, color: titleColor),
                  ),
                  Expanded(
                    child: Text(
                      editorTitle,
                      textAlign: TextAlign.center,
                      style: TextStyle(
                        color: titleColor,
                        fontSize: 18,
                        fontWeight: FontWeight.w800,
                        letterSpacing: 0.5,
                      ),
                    ),
                  ),
                  const SizedBox(width: 48),
                ],
              ),
            ),
            Expanded(
              child: ListView(
                padding: const EdgeInsets.fromLTRB(8, 4, 8, 18),
                children: <Widget>[
                  Text(
                    strings.rangeEditorInfo,
                    style: TextStyle(
                      color: subtitleColor,
                      fontSize: 14,
                      height: 1.15,
                      fontWeight: FontWeight.w600,
                    ),
                  ),
                  const SizedBox(height: 10),
                  _EditorLabel(
                    title: strings.rangeStart,
                    isDark: isDark,
                    enabled: _enabled,
                  ),
                  _EditorInputField(
                    controller: _startController,
                    textAlign: TextAlign.right,
                    keyboardType: TextInputType.number,
                    isDark: isDark,
                    enabled: _enabled,
                  ),
                  const SizedBox(height: 10),
                  _EditorLabel(
                    title: strings.rangeEnd,
                    isDark: isDark,
                    enabled: _enabled,
                  ),
                  _EditorInputField(
                    controller: _endController,
                    textAlign: TextAlign.right,
                    keyboardType: TextInputType.number,
                    isDark: isDark,
                    enabled: _enabled,
                  ),
                  const SizedBox(height: 10),
                  _EditorLabel(
                    title: strings.rangeMessage,
                    isDark: isDark,
                    enabled: _enabled,
                  ),
                  _EditorInputField(
                    controller: _messageController,
                    minLines: 3,
                    maxLines: 3,
                    textAlign: TextAlign.left,
                    keyboardType: TextInputType.text,
                    isDark: isDark,
                    enabled: _enabled,
                  ),
                  const SizedBox(height: 18),
                  _EditorColorPickerTile(
                    title: strings.rangeMessageColor,
                    color: _selectedColor,
                    isDark: isDark,
                    enabled: _enabled,
                    onTap: _enabled ? _pickColor : null,
                  ),
                  const SizedBox(height: 14),
                  _EditorToggleTile(
                    title: strings.rangeEnabled,
                    isDark: isDark,
                    value: _enabled,
                    onChanged: (bool value) {
                      setState(() {
                        _enabled = value;
                      });
                    },
                  ),
                  const SizedBox(height: 20),
                  Row(
                    mainAxisAlignment: MainAxisAlignment.center,
                    children: <Widget>[
                      SizedBox(
                        width: 154,
                        height: 46,
                        child: OutlinedButton(
                          onPressed: _save,
                          style: OutlinedButton.styleFrom(
                            foregroundColor: titleColor,
                            side: BorderSide(
                              color: isDark
                                  ? const Color(0xFF2D3640)
                                  : const Color(0xFFDDE3EE),
                            ),
                            backgroundColor:
                                isDark ? const Color(0xFF1B2027) : Colors.white,
                            shape: RoundedRectangleBorder(
                              borderRadius: BorderRadius.circular(14),
                            ),
                          ),
                          child: Text(
                            strings.save,
                            maxLines: 1,
                            softWrap: false,
                            style: const TextStyle(
                              fontSize: 15,
                              fontWeight: FontWeight.w800,
                              letterSpacing: 0.4,
                            ),
                          ),
                        ),
                      ),
                      if (!widget.isCreating) ...<Widget>[
                        const SizedBox(width: 12),
                        SizedBox(
                          width: 64,
                          height: 46,
                          child: OutlinedButton(
                            onPressed: widget.onDelete,
                            style: OutlinedButton.styleFrom(
                              foregroundColor: titleColor,
                              side: BorderSide(
                                color: isDark
                                    ? const Color(0xFF2D3640)
                                    : const Color(0xFFDDE3EE),
                              ),
                              backgroundColor:
                                  isDark ? const Color(0xFF1B2027) : Colors.white,
                              padding: EdgeInsets.zero,
                              shape: RoundedRectangleBorder(
                                borderRadius: BorderRadius.circular(14),
                              ),
                            ),
                            child: const Icon(
                              Icons.delete_forever_outlined,
                              size: 24,
                            ),
                          ),
                        ),
                      ],
                    ],
                  ),
                ],
              ),
            ),
          ],
        ),
      ),
    );
  }
}

class _SettingsHeader extends StatelessWidget {
  const _SettingsHeader({
    required this.title,
    required this.isDark,
  });

  final String title;
  final bool isDark;

  @override
  Widget build(BuildContext context) {
    return Padding(
      padding: EdgeInsets.only(top: 4, bottom: 2),
      child: Center(
        child: Text(
          title,
          style: TextStyle(
            color: isDark ? const Color(0xFFF5F7FA) : const Color(0xFF2E2626),
            fontSize: 18,
            fontWeight: FontWeight.w800,
            letterSpacing: 0.8,
          ),
        ),
      ),
    );
  }
}

class _TopCardsRow extends StatelessWidget {
  const _TopCardsRow({
    required this.leftTitle,
    required this.rightTitle,
    required this.isDark,
    this.onLeftTap,
    this.onRightTap,
  });

  final String leftTitle;
  final String rightTitle;
  final bool isDark;
  final VoidCallback? onLeftTap;
  final VoidCallback? onRightTap;

  @override
  Widget build(BuildContext context) {
    return Row(
      children: <Widget>[
        Expanded(
          child: _SettingsCard(
            title: leftTitle,
            isDark: isDark,
            onTap: onLeftTap,
          ),
        ),
        const SizedBox(width: 8),
        Expanded(
          child: _SettingsCard(
            title: rightTitle,
            isDark: isDark,
            onTap: onRightTap,
          ),
        ),
      ],
    );
  }
}

class _SettingsCard extends StatelessWidget {
  const _SettingsCard({
    required this.title,
    required this.isDark,
    this.onTap,
  });

  final String title;
  final bool isDark;
  final VoidCallback? onTap;

  @override
  Widget build(BuildContext context) {
    return Material(
      color: Colors.transparent,
      child: InkWell(
        borderRadius: BorderRadius.circular(10),
        onTap: onTap,
        child: Container(
          height: 108,
          decoration: BoxDecoration(
            color: isDark ? const Color(0xFF1C2128) : const Color(0xFFF1F4FA),
            borderRadius: BorderRadius.circular(10),
            border: Border.all(
              color: isDark ? const Color(0xFF2D3640) : const Color(0xFFDDE3EE),
            ),
          ),
          alignment: Alignment.center,
          child: Text(
            title,
            textAlign: TextAlign.center,
            style: TextStyle(
              color: isDark ? const Color(0xFFF5F7FA) : const Color(0xFF322A2A),
              fontSize: 15,
              height: 1.15,
              fontWeight: FontWeight.w700,
            ),
          ),
        ),
      ),
    );
  }
}

class _SettingsValueTile extends StatelessWidget {
  const _SettingsValueTile({
    required this.title,
    this.isDark = false,
    this.value,
    this.onTap,
  });

  final String title;
  final bool isDark;
  final String? value;
  final VoidCallback? onTap;

  @override
  Widget build(BuildContext context) {
    return Material(
      color: Colors.transparent,
      child: InkWell(
        borderRadius: BorderRadius.circular(10),
        onTap: onTap,
        child: Container(
          margin: const EdgeInsets.only(top: 8),
          padding: const EdgeInsets.symmetric(horizontal: 10, vertical: 14),
          decoration: _tileDecoration(isDark),
          child: Row(
            children: <Widget>[
              Expanded(
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: <Widget>[
                    Text(
                      title,
                      style: TextStyle(
                        color: isDark ? const Color(0xFFF5F7FA) : const Color(0xFF2E2626),
                        fontSize: 15,
                        fontWeight: FontWeight.w600,
                      ),
                    ),
                  ],
                ),
              ),
              if (value != null)
                Container(
                  padding:
                      const EdgeInsets.symmetric(horizontal: 7, vertical: 2),
                  decoration: BoxDecoration(
                    color: isDark ? const Color(0xFF252B33) : const Color(0xFFF7F7F9),
                    borderRadius: BorderRadius.circular(4),
                    border: Border.all(
                      color: isDark ? const Color(0xFF313943) : const Color(0xFFE3E7EE),
                    ),
                  ),
                  child: Text(
                    value!,
                    style: TextStyle(
                      color: isDark ? const Color(0xFFABB4C0) : const Color(0xFF9197A2),
                      fontSize: 11,
                      fontWeight: FontWeight.w600,
                    ),
                  ),
                ),
              const SizedBox(width: 8),
              Icon(
                Icons.chevron_right,
                color: isDark ? Color(0xFF7C8795) : Color(0xFFC5CBD5),
                size: 18,
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class _SettingsArrowTile extends StatelessWidget {
  const _SettingsArrowTile({
    required this.title,
    this.isDark = false,
    this.onTap,
  });

  final String title;
  final bool isDark;
  final VoidCallback? onTap;

  @override
  Widget build(BuildContext context) {
    return Material(
      color: Colors.transparent,
      child: InkWell(
        borderRadius: BorderRadius.circular(10),
        onTap: onTap,
        child: Container(
          margin: const EdgeInsets.only(top: 8),
          padding: const EdgeInsets.symmetric(horizontal: 10, vertical: 15),
          decoration: _tileDecoration(isDark),
          child: Row(
            children: <Widget>[
              Expanded(
                child: Text(
                  title,
                  style: TextStyle(
                    color: isDark ? const Color(0xFFF5F7FA) : const Color(0xFF2E2626),
                    fontSize: 15,
                    fontWeight: FontWeight.w600,
                  ),
                ),
              ),
              Icon(
                Icons.chevron_right,
                color: isDark ? Color(0xFF7C8795) : Color(0xFFC5CBD5),
                size: 18,
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class _SettingsSwitchTile extends StatelessWidget {
  const _SettingsSwitchTile({
    required this.title,
    required this.value,
    required this.onChanged,
    this.isDark = false,
  });

  final String title;
  final bool value;
  final bool isDark;
  final ValueChanged<bool> onChanged;

  @override
  Widget build(BuildContext context) {
    return Container(
      margin: const EdgeInsets.only(top: 8),
      padding: const EdgeInsets.symmetric(horizontal: 10, vertical: 12),
      decoration: _tileDecoration(isDark),
      child: Row(
        children: <Widget>[
          Expanded(
            child: Text(
              title,
              style: TextStyle(
                color: isDark ? const Color(0xFFF5F7FA) : const Color(0xFF2E2626),
                fontSize: 15,
                height: 1.1,
                fontWeight: FontWeight.w600,
              ),
            ),
          ),
          Switch(
            value: value,
            onChanged: onChanged,
            activeThumbColor: Colors.white,
            activeTrackColor: Colors.black,
            inactiveThumbColor: const Color(0xFF766A78),
            inactiveTrackColor: const Color(0xFFD8D0DA),
            materialTapTargetSize: MaterialTapTargetSize.shrinkWrap,
          ),
        ],
      ),
    );
  }
}

class _RangeTile extends StatelessWidget {
  const _RangeTile({
    required this.color,
    required this.range,
    required this.description,
  });

  final Color color;
  final String range;
  final String description;

  @override
  Widget build(BuildContext context) {
    return Container(
      margin: const EdgeInsets.only(top: 14),
      padding: const EdgeInsets.fromLTRB(12, 12, 12, 10),
      decoration: BoxDecoration(
        color: Colors.white,
        borderRadius: BorderRadius.circular(14),
        border: Border.all(color: const Color(0xFFDDE3EE)),
      ),
      child: Row(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: <Widget>[
          Container(
            width: 18,
            height: 18,
            margin: const EdgeInsets.only(top: 3),
            decoration: BoxDecoration(
              color: color,
              shape: BoxShape.circle,
            ),
          ),
          const SizedBox(width: 14),
          Expanded(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: <Widget>[
                Text(
                  range,
                  style: const TextStyle(
                    color: Color(0xFF3A3232),
                    fontSize: 17,
                    fontWeight: FontWeight.w700,
                  ),
                ),
                const SizedBox(height: 4),
                Text(
                  description,
                  style: const TextStyle(
                    color: Color(0xFF989498),
                    fontSize: 14,
                    fontWeight: FontWeight.w600,
                  ),
                ),
              ],
            ),
          ),
          const SizedBox(width: 8),
          const Padding(
            padding: EdgeInsets.only(top: 5),
            child: Icon(
              Icons.chevron_right,
              color: Color(0xFF1C1C1C),
              size: 22,
            ),
          ),
        ],
      ),
    );
  }
}

class _RangeEditorLaunchTile extends StatelessWidget {
  const _RangeEditorLaunchTile({
    required this.language,
    required this.isDark,
    required this.data,
    this.onTap,
  });

  final AppLanguage language;
  final bool isDark;
  final RangeItemData data;
  final VoidCallback? onTap;

  @override
  Widget build(BuildContext context) {
    final AppStrings strings = AppStrings.of(language);
    return Material(
      color: Colors.transparent,
      child: InkWell(
        borderRadius: BorderRadius.circular(14),
        onTap: onTap,
          child: Container(
          margin: const EdgeInsets.only(top: 14),
          padding: const EdgeInsets.fromLTRB(12, 12, 12, 10),
          decoration: BoxDecoration(
            color: data.enabled
                ? (isDark ? const Color(0xFF1B2027) : Colors.white)
                : (isDark ? const Color(0xFF171B21) : const Color(0xFFF7F8FB)),
            borderRadius: BorderRadius.circular(14),
            border: Border.all(
              color: data.enabled
                  ? (isDark ? const Color(0xFF2D3640) : const Color(0xFFDDE3EE))
                  : (isDark ? const Color(0xFF232A32) : const Color(0xFFE7EBF1)),
            ),
          ),
          child: Row(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: <Widget>[
              Container(
                width: 18,
                height: 18,
                margin: const EdgeInsets.only(top: 3),
                decoration: BoxDecoration(
                  color: data.enabled ? data.color : const Color(0xFFD4D8DE),
                  shape: BoxShape.circle,
                ),
              ),
              const SizedBox(width: 14),
              Expanded(
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: <Widget>[
                    Text(
                      data.rangeLabel(strings),
                      style: TextStyle(
                        color: data.enabled
                            ? (isDark ? const Color(0xFFF5F7FA) : const Color(0xFF3A3232))
                            : const Color(0xFFAEB5BE),
                        fontSize: 17,
                        fontWeight: FontWeight.w700,
                      ),
                    ),
                    const SizedBox(height: 4),
                    Text(
                      data.message,
                      style: TextStyle(
                        color: data.enabled
                            ? (isDark ? const Color(0xFF96A0AD) : const Color(0xFF989498))
                            : const Color(0xFFC0C6CF),
                        fontSize: 14,
                        fontWeight: FontWeight.w600,
                      ),
                    ),
                  ],
                ),
              ),
              const SizedBox(width: 8),
              Padding(
                padding: EdgeInsets.only(top: 5),
                child: Icon(
                  Icons.chevron_right,
                  color: data.enabled
                      ? (isDark ? const Color(0xFFF5F7FA) : const Color(0xFF1C1C1C))
                      : const Color(0xFFC0C6CF),
                  size: 22,
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class _EditorLabel extends StatelessWidget {
  const _EditorLabel({
    required this.title,
    this.isDark = false,
    this.enabled = true,
  });

  final String title;
  final bool isDark;
  final bool enabled;

  @override
  Widget build(BuildContext context) {
    return Padding(
      padding: const EdgeInsets.only(left: 8, bottom: 6),
        child: Text(
        title,
        style: TextStyle(
          color: enabled
              ? (isDark ? const Color(0xFFB7C0CB) : const Color(0xFF878184))
              : const Color(0xFFBFC5CD),
          fontSize: 18,
          fontWeight: FontWeight.w700,
        ),
      ),
    );
  }
}

class _EditorInputField extends StatelessWidget {
  const _EditorInputField({
    required this.controller,
    required this.textAlign,
    required this.keyboardType,
    this.isDark = false,
    this.enabled = true,
    this.minLines = 1,
    this.maxLines = 1,
  });

  final TextEditingController controller;
  final TextAlign textAlign;
  final TextInputType keyboardType;
  final bool isDark;
  final bool enabled;
  final int minLines;
  final int maxLines;

  @override
  Widget build(BuildContext context) {
    return Container(
      padding: const EdgeInsets.all(10),
      decoration: BoxDecoration(
        color: enabled
            ? (isDark ? const Color(0xFF1B2027) : Colors.white)
            : (isDark ? const Color(0xFF171B21) : const Color(0xFFF7F8FB)),
        borderRadius: BorderRadius.circular(14),
        border: Border.all(
          color: enabled
              ? (isDark ? const Color(0xFF2D3640) : const Color(0xFFDDE3EE))
              : (isDark ? const Color(0xFF232A32) : const Color(0xFFE7EBF1)),
        ),
      ),
      child: TextField(
        controller: controller,
        enabled: enabled,
        keyboardType: keyboardType,
        minLines: minLines,
        maxLines: maxLines,
        textAlign: textAlign,
        style: TextStyle(
          color: enabled
              ? (isDark ? const Color(0xFFF5F7FA) : const Color(0xFF352D2D))
              : const Color(0xFFADB5BF),
          fontSize: 18,
          fontWeight: FontWeight.w700,
        ),
        decoration: InputDecoration(
          isDense: true,
          filled: true,
          fillColor: enabled
              ? (isDark ? const Color(0xFF252B33) : const Color(0xFFF7F8FB))
              : (isDark ? const Color(0xFF1E242C) : const Color(0xFFF1F3F6)),
          contentPadding: EdgeInsets.symmetric(
            horizontal: 12,
            vertical: maxLines > 1 ? 14 : 16,
          ),
          border: OutlineInputBorder(
            borderRadius: BorderRadius.circular(10),
            borderSide: BorderSide.none,
          ),
          enabledBorder: OutlineInputBorder(
            borderRadius: BorderRadius.circular(10),
            borderSide: BorderSide.none,
          ),
          focusedBorder: OutlineInputBorder(
            borderRadius: BorderRadius.circular(10),
            borderSide: BorderSide(
              color: isDark ? const Color(0xFF44505E) : const Color(0xFFD6DCE6),
            ),
          ),
        ),
      ),
    );
  }
}

class _EditorColorPickerTile extends StatelessWidget {
  const _EditorColorPickerTile({
    required this.title,
    required this.color,
    this.isDark = false,
    this.enabled = true,
    this.onTap,
  });

  final String title;
  final Color color;
  final bool isDark;
  final bool enabled;
  final VoidCallback? onTap;

  @override
  Widget build(BuildContext context) {
    return Material(
      color: Colors.transparent,
      child: InkWell(
        borderRadius: BorderRadius.circular(14),
        onTap: onTap,
        child: Container(
          padding: const EdgeInsets.symmetric(horizontal: 12, vertical: 14),
          decoration: BoxDecoration(
            color: enabled
                ? (isDark ? const Color(0xFF1B2027) : Colors.white)
                : (isDark ? const Color(0xFF171B21) : const Color(0xFFF7F8FB)),
            borderRadius: BorderRadius.circular(14),
            border: Border.all(
              color: enabled
                  ? (isDark ? const Color(0xFF2D3640) : const Color(0xFFDDE3EE))
                  : (isDark ? const Color(0xFF232A32) : const Color(0xFFE7EBF1)),
            ),
          ),
          child: Row(
            children: <Widget>[
              Expanded(
                child: Text(
                  title,
                  style: TextStyle(
                    color: enabled
                        ? (isDark ? const Color(0xFFF5F7FA) : const Color(0xFF352D2D))
                        : const Color(0xFFADB5BF),
                    fontSize: 18,
                    fontWeight: FontWeight.w700,
                  ),
                ),
              ),
              Container(
                width: 24,
                height: 24,
                decoration: BoxDecoration(
                  color: enabled ? color : const Color(0xFFD4D8DE),
                  shape: BoxShape.circle,
                ),
              ),
              const SizedBox(width: 8),
              Icon(
                Icons.chevron_right,
                color: isDark ? const Color(0xFF7C8795) : const Color(0xFFAAB1BC),
                size: 20,
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class _EditorToggleTile extends StatelessWidget {
  const _EditorToggleTile({
    required this.title,
    this.isDark = false,
    required this.value,
    required this.onChanged,
  });

  final String title;
  final bool isDark;
  final bool value;
  final ValueChanged<bool> onChanged;

  @override
  Widget build(BuildContext context) {
    return Container(
      padding: const EdgeInsets.symmetric(horizontal: 12, vertical: 14),
      decoration: BoxDecoration(
        color: isDark ? const Color(0xFF1B2027) : Colors.white,
        borderRadius: BorderRadius.circular(14),
        border: Border.all(
          color: isDark ? const Color(0xFF2D3640) : const Color(0xFFDDE3EE),
        ),
      ),
      child: Row(
        children: <Widget>[
          Expanded(
            child: Text(
              title,
              style: TextStyle(
                color: isDark ? const Color(0xFFF5F7FA) : const Color(0xFF352D2D),
                fontSize: 18,
                fontWeight: FontWeight.w700,
              ),
            ),
          ),
          Switch(
            value: value,
            onChanged: onChanged,
            activeThumbColor: Colors.white,
            activeTrackColor: Colors.black,
            inactiveThumbColor: const Color(0xFF766A78),
            inactiveTrackColor: const Color(0xFFD8D0DA),
            materialTapTargetSize: MaterialTapTargetSize.shrinkWrap,
          ),
        ],
      ),
    );
  }
}

class _ColorSpectrumSquare extends StatelessWidget {
  const _ColorSpectrumSquare({
    required this.hue,
    required this.saturation,
    required this.value,
    required this.onChanged,
  });

  final double hue;
  final double saturation;
  final double value;
  final void Function(double saturation, double value) onChanged;

  @override
  Widget build(BuildContext context) {
    return LayoutBuilder(
      builder: (BuildContext context, BoxConstraints constraints) {
        final double knobLeft = saturation * constraints.maxWidth;
        final double knobTop = (1 - value) * constraints.maxHeight;

        void update(Offset localPosition) {
          final double newSaturation =
              (localPosition.dx / constraints.maxWidth).clamp(0.0, 1.0);
          final double newValue =
              (1 - (localPosition.dy / constraints.maxHeight)).clamp(0.0, 1.0);
          onChanged(newSaturation, newValue);
        }

        return GestureDetector(
          onPanDown: (DragDownDetails details) => update(details.localPosition),
          onPanUpdate: (DragUpdateDetails details) => update(details.localPosition),
          child: Stack(
            clipBehavior: Clip.none,
            children: <Widget>[
              Container(
                decoration: BoxDecoration(
                  border: Border.all(color: const Color(0xFFDBDBDB)),
                  gradient: LinearGradient(
                    colors: <Color>[
                      Colors.white,
                      HSVColor.fromAHSV(1, hue, 1, 1).toColor(),
                    ],
                  ),
                ),
              ),
              Container(
                decoration: const BoxDecoration(
                  gradient: LinearGradient(
                    begin: Alignment.topCenter,
                    end: Alignment.bottomCenter,
                    colors: <Color>[
                      Colors.transparent,
                      Colors.black,
                    ],
                  ),
                ),
              ),
              Positioned(
                left: knobLeft - 9,
                top: knobTop - 9,
                child: Container(
                  width: 18,
                  height: 18,
                  decoration: BoxDecoration(
                    shape: BoxShape.circle,
                    border: Border.all(color: Colors.white, width: 2),
                    boxShadow: const <BoxShadow>[
                      BoxShadow(
                        color: Color(0x55000000),
                        blurRadius: 2,
                      ),
                    ],
                  ),
                ),
              ),
            ],
          ),
        );
      },
    );
  }
}

class _HueSliderBar extends StatelessWidget {
  const _HueSliderBar({
    required this.hue,
    required this.onChanged,
  });

  final double hue;
  final ValueChanged<double> onChanged;

  @override
  Widget build(BuildContext context) {
    return LayoutBuilder(
      builder: (BuildContext context, BoxConstraints constraints) {
        final double knobTop = (hue / 360) * constraints.maxHeight;

        void update(Offset localPosition) {
          final double newHue =
              ((localPosition.dy / constraints.maxHeight) * 360).clamp(0.0, 360.0);
          onChanged(newHue == 360 ? 359.9 : newHue);
        }

        return GestureDetector(
          onPanDown: (DragDownDetails details) => update(details.localPosition),
          onPanUpdate: (DragUpdateDetails details) => update(details.localPosition),
          child: Stack(
            clipBehavior: Clip.none,
            children: <Widget>[
              Container(
                decoration: BoxDecoration(
                  border: Border.all(color: const Color(0xFFDBDBDB)),
                  gradient: const LinearGradient(
                    begin: Alignment.topCenter,
                    end: Alignment.bottomCenter,
                    colors: <Color>[
                      Color(0xFFFF0000),
                      Color(0xFFFF00FF),
                      Color(0xFF0000FF),
                      Color(0xFF00FFFF),
                      Color(0xFF00FF00),
                      Color(0xFFFFFF00),
                      Color(0xFFFF0000),
                    ],
                  ),
                ),
              ),
              Positioned(
                left: -6,
                top: knobTop - 9,
                child: Row(
                  children: <Widget>[
                    CustomPaint(size: const Size(8, 16), painter: _HueArrowPainter()),
                    Container(
                      width: 18,
                      height: 18,
                      decoration: BoxDecoration(
                        shape: BoxShape.circle,
                        color: Colors.transparent,
                        border: Border.all(color: Colors.white, width: 2),
                        boxShadow: const <BoxShadow>[
                          BoxShadow(
                            color: Color(0x55000000),
                            blurRadius: 2,
                          ),
                        ],
                      ),
                    ),
                  ],
                ),
              ),
            ],
          ),
        );
      },
    );
  }
}

class _HueArrowPainter extends CustomPainter {
  @override
  void paint(Canvas canvas, Size size) {
    final Paint paint = Paint()..color = const Color(0xFF8C8C8C);
    final Path path = Path()
      ..moveTo(0, 0)
      ..lineTo(size.width, size.height / 2)
      ..lineTo(0, size.height)
      ..close();
    canvas.drawPath(path, paint);
  }

  @override
  bool shouldRepaint(covariant CustomPainter oldDelegate) => false;
}

class _ColorPreviewBox extends StatelessWidget {
  const _ColorPreviewBox({required this.color});

  final Color color;

  @override
  Widget build(BuildContext context) {
    return Container(
      width: 86,
      height: 44,
      decoration: BoxDecoration(
        color: color,
        border: Border.all(color: const Color(0xFFDBDBDB)),
      ),
    );
  }
}


class _AddButton extends StatelessWidget {
  const _AddButton({
    required this.title,
    this.isDark = false,
    this.onPressed,
  });

  final String title;
  final bool isDark;
  final VoidCallback? onPressed;

  @override
  Widget build(BuildContext context) {
    return Center(
      child: SizedBox(
        width: 134,
        height: 48,
        child: OutlinedButton(
          onPressed: onPressed,
          style: OutlinedButton.styleFrom(
            foregroundColor:
                isDark ? const Color(0xFFF5F7FA) : const Color(0xFF3A3232),
            side: BorderSide(
              color: isDark ? const Color(0xFF2D3640) : const Color(0xFFDDE3EE),
            ),
            backgroundColor: isDark ? const Color(0xFF1B2027) : Colors.white,
            shape: RoundedRectangleBorder(
              borderRadius: BorderRadius.circular(14),
            ),
          ),
          child: Text(
            title,
            style: const TextStyle(
              fontSize: 15,
              fontWeight: FontWeight.w800,
              letterSpacing: 0.4,
            ),
          ),
        ),
      ),
    );
  }
}

class _SelectionBottomSheet extends StatelessWidget {
  const _SelectionBottomSheet({
    required this.title,
    required this.options,
    required this.selectedValue,
  });

  final String title;
  final List<String> options;
  final String selectedValue;

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);
    final bool isDark = theme.brightness == Brightness.dark;
    return Container(
      decoration: BoxDecoration(
        color: isDark ? const Color(0xFF1B2027) : Colors.white,
        borderRadius: const BorderRadius.vertical(top: Radius.circular(34)),
      ),
      padding: const EdgeInsets.fromLTRB(24, 10, 24, 18),
      child: SafeArea(
        top: false,
        child: Column(
          mainAxisSize: MainAxisSize.min,
          children: <Widget>[
            Container(
              width: 54,
              height: 5,
              decoration: BoxDecoration(
                color: isDark ? const Color(0xFF4C5866) : const Color(0xFFB8C0CB),
                borderRadius: BorderRadius.circular(999),
              ),
            ),
            const SizedBox(height: 28),
            Text(
              title,
              textAlign: TextAlign.center,
              style: TextStyle(
                color: isDark ? const Color(0xFFF5F7FA) : const Color(0xFF332A2A),
                fontSize: 18,
                fontWeight: FontWeight.w700,
              ),
            ),
            const SizedBox(height: 28),
            for (int i = 0; i < options.length; i++) ...<Widget>[
              InkWell(
                onTap: () {
                  Navigator.of(context).pop(options[i]);
                },
                child: Padding(
                  padding: const EdgeInsets.symmetric(vertical: 14),
                  child: Row(
                    children: <Widget>[
                      Expanded(
                        child: Text(
                          options[i],
                          style: TextStyle(
                            color:
                                isDark ? const Color(0xFFF5F7FA) : const Color(0xFF332A2A),
                            fontSize: 16,
                            fontWeight: FontWeight.w600,
                          ),
                        ),
                      ),
                      _SelectionIndicator(
                        isDark: isDark,
                        selected: options[i] == selectedValue,
                      ),
                    ],
                  ),
                ),
              ),
              if (i != options.length - 1)
                Divider(
                  height: 1,
                  thickness: 1,
                  color: isDark ? Color(0xFF2D3640) : Color(0xFFD7DDE6),
                ),
            ],
          ],
        ),
      ),
    );
  }
}

class _SelectionIndicator extends StatelessWidget {
  const _SelectionIndicator({
    required this.selected,
    this.isDark = false,
  });

  final bool selected;
  final bool isDark;

  @override
  Widget build(BuildContext context) {
    return Container(
      width: 24,
      height: 24,
      decoration: BoxDecoration(
        shape: BoxShape.circle,
        border: Border.all(
          color: selected
              ? (isDark ? Colors.white : Colors.black)
              : const Color(0xFF9EABB9),
          width: 2,
        ),
      ),
      child: selected
          ? Center(
              child: Container(
                width: 10,
                height: 10,
                decoration: BoxDecoration(
                  color: isDark ? Colors.white : Colors.black,
                  shape: BoxShape.circle,
                ),
              ),
            )
          : null,
    );
  }
}

BoxDecoration _tileDecoration(bool isDark) {
  return BoxDecoration(
    color: isDark ? const Color(0xFF151A20) : Colors.white,
    borderRadius: BorderRadius.circular(10),
    border: Border.all(
      color: isDark ? const Color(0xFF2A3038) : const Color(0xFFE0E5ED),
    ),
  );
}

