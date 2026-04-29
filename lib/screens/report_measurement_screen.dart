import 'dart:math' as math;

import 'package:flutter/material.dart';
import 'package:flutter_svg/flutter_svg.dart';

import '../app_settings.dart';
import '../models/app_models.dart';

class ReportMeasurementScreen extends StatelessWidget {
  const ReportMeasurementScreen({
    super.key,
    required this.animationDuration,
    required this.language,
    required this.theme,
    required this.session,
    required this.isConnected,
    required this.hasLiveMeasurement,
    required this.pointLabel,
    required this.displayTimeLabel,
    required this.liveValueLabel,
    required this.liveStatusMessage,
    required this.onPartSelected,
    required this.onPointSelected,
    required this.onCapturePressed,
    required this.onFinishPressed,
    required this.onBackPressed,
  });

  final Duration animationDuration;
  final AppLanguage language;
  final AppThemeVariant theme;
  final ActiveReportSession session;
  final bool isConnected;
  final bool hasLiveMeasurement;
  final String pointLabel;
  final String displayTimeLabel;
  final String liveValueLabel;
  final String liveStatusMessage;
  final ValueChanged<String> onPartSelected;
  final ValueChanged<String> onPointSelected;
  final VoidCallback onCapturePressed;
  final VoidCallback onFinishPressed;
  final VoidCallback onBackPressed;

  bool get _isRussian => language == AppLanguage.russian;

  @override
  Widget build(BuildContext context) {
    final ReportPartTemplate? selectedPart = session.selectedPartId == null
        ? null
        : session.template.parts.cast<ReportPartTemplate?>().firstWhere(
            (ReportPartTemplate? item) => item?.id == session.selectedPartId,
            orElse: () => null,
          );
    final _MeasurementColors colors =
        _MeasurementColors.of(theme == AppThemeVariant.dark);

    return ColoredBox(
      color: colors.pageBackground,
      child: SafeArea(
        child: Column(
          children: <Widget>[
            _Header(
              title: _isRussian ? 'Измерения' : 'Measurements',
              colors: colors,
              onBackPressed: onBackPressed,
              onFinishPressed: onFinishPressed,
            ),
            Expanded(
              child: ListView(
                padding: const EdgeInsets.fromLTRB(14, 8, 14, 20),
                children: <Widget>[
                  _MeasurementPanel(
                    isRussian: _isRussian,
                    hasLiveMeasurement: hasLiveMeasurement,
                    pointLabel: pointLabel,
                    displayTimeLabel: displayTimeLabel,
                    liveValueLabel: liveValueLabel,
                    liveStatusMessage: liveStatusMessage,
                    isConnected: isConnected,
                    colors: colors,
                  ),
                  const SizedBox(height: 10),
                  _SchemeCanvas(
                    animationDuration: animationDuration,
                    session: session,
                    selectedPart: selectedPart,
                    onPointSelected: onPointSelected,
                    isRussian: _isRussian,
                    colors: colors,
                  ),
                  const SizedBox(height: 14),
                  ...session.template.parts.map(
                    (ReportPartTemplate part) => Padding(
                      padding: const EdgeInsets.only(bottom: 10),
                      child: _PartTile(
                        label: part.label,
                        savedCount: session.measurements
                            .where((ReportMeasurementRecord item) => item.partId == part.id)
                            .length,
                        totalCount: part.points.length,
                        isSelected: session.selectedPartId == part.id,
                        colors: colors,
                        onTap: () => onPartSelected(part.id),
                      ),
                    ),
                  ),
                  const SizedBox(height: 8),
                  _ActionButton(
                    label: _isRussian
                        ? 'Сохранить текущее значение'
                        : 'Save current value',
                    filled: true,
                    colors: colors,
                    onPressed: selectedPart == null ? null : onCapturePressed,
                  ),
                  const SizedBox(height: 12),
                  _ActionButton(
                    label: _isRussian ? 'Завершить отчет' : 'Finish report',
                    filled: false,
                    colors: colors,
                    onPressed: onFinishPressed,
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

class _Header extends StatelessWidget {
  const _Header({
    required this.title,
    required this.colors,
    required this.onBackPressed,
    required this.onFinishPressed,
  });

  final String title;
  final _MeasurementColors colors;
  final VoidCallback onBackPressed;
  final VoidCallback onFinishPressed;

  @override
  Widget build(BuildContext context) {
    return Padding(
      padding: const EdgeInsets.fromLTRB(6, 2, 6, 10),
      child: Row(
        children: <Widget>[
          IconButton(
            onPressed: onBackPressed,
            icon: Icon(Icons.arrow_back, color: colors.headerColor, size: 28),
          ),
          Expanded(
            child: Text(
              title,
              textAlign: TextAlign.center,
              style: TextStyle(
                color: colors.headerColor,
                fontSize: 20,
                fontWeight: FontWeight.w500,
              ),
            ),
          ),
          IconButton(
            onPressed: onFinishPressed,
            icon: Icon(Icons.arrow_forward, color: colors.headerColor, size: 28),
          ),
        ],
      ),
    );
  }
}

class _MeasurementPanel extends StatelessWidget {
  const _MeasurementPanel({
    required this.isRussian,
    required this.hasLiveMeasurement,
    required this.pointLabel,
    required this.displayTimeLabel,
    required this.liveValueLabel,
    required this.liveStatusMessage,
    required this.isConnected,
    required this.colors,
  });

  final bool isRussian;
  final bool hasLiveMeasurement;
  final String pointLabel;
  final String displayTimeLabel;
  final String liveValueLabel;
  final String liveStatusMessage;
  final bool isConnected;
  final _MeasurementColors colors;

  @override
  Widget build(BuildContext context) {
    final _ValueParts liveParts = _splitValue(liveValueLabel);

    return Container(
      padding: const EdgeInsets.fromLTRB(10, 8, 10, 10),
      decoration: BoxDecoration(
        color: colors.panelBackground,
        borderRadius: BorderRadius.circular(18),
        border: Border.all(color: colors.panelBorder, width: 1.2),
      ),
      child: Column(
        children: <Widget>[
          Row(
            children: <Widget>[
              Text(
                pointLabel,
                style: TextStyle(
                  color: colors.primaryText,
                  fontSize: 22,
                  fontWeight: FontWeight.w700,
                ),
              ),
              const Spacer(),
              Icon(Icons.access_time, color: colors.panelBorder, size: 20),
              const SizedBox(width: 6),
              Text(
                hasLiveMeasurement ? displayTimeLabel : '--:--',
                style: TextStyle(
                  color: colors.primaryText,
                  fontSize: 18,
                  fontWeight: FontWeight.w500,
                ),
              ),
            ],
          ),
          const SizedBox(height: 8),
          Row(
            crossAxisAlignment: CrossAxisAlignment.center,
            children: <Widget>[
              Container(
                width: 34,
                height: 34,
                decoration: BoxDecoration(
                  shape: BoxShape.circle,
                  border: Border.all(
                    color: isConnected ? const Color(0xFF76FF86) : colors.panelBorder,
                  ),
                ),
              ),
              const SizedBox(width: 28),
              Expanded(
                child: RichText(
                  text: TextSpan(
                    children: <InlineSpan>[
                      TextSpan(
                        text: hasLiveMeasurement ? liveParts.value : '----',
                        style: TextStyle(
                          color: colors.valueText,
                          fontSize: 34,
                          fontWeight: FontWeight.w700,
                          letterSpacing: 1.2,
                        ),
                      ),
                      if (hasLiveMeasurement)
                        TextSpan(
                          text: liveParts.unit,
                          style: TextStyle(
                            color: colors.primaryText,
                            fontSize: 20,
                            fontWeight: FontWeight.w700,
                          ),
                        ),
                    ],
                  ),
                  maxLines: 1,
                  overflow: TextOverflow.ellipsis,
                ),
              ),
            ],
          ),
          const SizedBox(height: 6),
          Align(
            alignment: Alignment.centerLeft,
            child: Text(
              hasLiveMeasurement
                  ? liveStatusMessage.toUpperCase()
                  : (isRussian
                      ? 'НЕТ ДАННЫХ С ТОЛЩИНОМЕРА'
                      : 'NO LIVE DATA FROM GAUGE'),
              style: TextStyle(
                color: colors.secondaryText,
                fontSize: 12,
                fontWeight: FontWeight.w600,
                letterSpacing: 0.4,
              ),
            ),
          ),
        ],
      ),
    );
  }

  static _ValueParts _splitValue(String value) {
    final int index = value.lastIndexOf(' ');
    if (index <= 0 || index >= value.length - 1) {
      return _ValueParts(value: value, unit: '');
    }
    return _ValueParts(
      value: value.substring(0, index),
      unit: ' ${value.substring(index + 1)}',
    );
  }
}

class _ValueParts {
  const _ValueParts({required this.value, required this.unit});

  final String value;
  final String unit;
}

class _SchemeCanvas extends StatelessWidget {
  const _SchemeCanvas({
    required this.animationDuration,
    required this.session,
    required this.selectedPart,
    required this.onPointSelected,
    required this.isRussian,
    required this.colors,
  });

  final Duration animationDuration;
  final ActiveReportSession session;
  final ReportPartTemplate? selectedPart;
  final ValueChanged<String> onPointSelected;
  final bool isRussian;
  final _MeasurementColors colors;

  @override
  Widget build(BuildContext context) {
    return Container(
      padding: const EdgeInsets.all(10),
      decoration: BoxDecoration(
        color: colors.schemeBackground,
        borderRadius: BorderRadius.circular(12),
        border: Border.all(color: colors.schemeBorder),
      ),
      child: selectedPart == null
          ? _BodyOverview(template: session.template)
          : _SelectedPartView(
              animationDuration: animationDuration,
              session: session,
              selectedPart: selectedPart!,
              onPointSelected: onPointSelected,
              isRussian: isRussian,
              colors: colors,
            ),
    );
  }
}

class _BodyOverview extends StatelessWidget {
  const _BodyOverview({required this.template});

  final ReportBodyTemplate template;

  @override
  Widget build(BuildContext context) {
    return AspectRatio(
      aspectRatio: _SchemeAssets.overviewAspectRatio(template.bodyId),
      child: SvgPicture.asset(
        _SchemeAssets.overviewAsset(template.bodyId),
        fit: BoxFit.contain,
      ),
    );
  }
}

class _SelectedPartView extends StatelessWidget {
  const _SelectedPartView({
    required this.session,
    required this.selectedPart,
    required this.animationDuration,
    required this.onPointSelected,
    required this.isRussian,
    required this.colors,
  });

  final ActiveReportSession session;
  final ReportPartTemplate selectedPart;
  final Duration animationDuration;
  final ValueChanged<String> onPointSelected;
  final bool isRussian;
  final _MeasurementColors colors;

  @override
  Widget build(BuildContext context) {
    final int savedCount = session.measurements
        .where((ReportMeasurementRecord item) => item.partId == selectedPart.id)
        .length;
    const double designWidth = 350;
    const double designHeight = 400;

    return Column(
      crossAxisAlignment: CrossAxisAlignment.start,
      children: <Widget>[
        Text(
          selectedPart.label,
          style: TextStyle(
            color: colors.schemeTitle,
            fontSize: 17,
            fontWeight: FontWeight.w700,
          ),
        ),
        const SizedBox(height: 4),
        Text(
          isRussian
              ? 'Выберите точку на выбранной детали'
              : 'Choose a point on the selected part',
          style: TextStyle(
            color: colors.schemeSubtitle,
            fontSize: 13,
            fontWeight: FontWeight.w500,
          ),
        ),
        const SizedBox(height: 10),
        AspectRatio(
          aspectRatio: designWidth / designHeight,
          child: LayoutBuilder(
            builder: (BuildContext context, BoxConstraints constraints) {
              final double scaleX = constraints.maxWidth / designWidth;
              final double scaleY = constraints.maxHeight / designHeight;

              return Stack(
                children: <Widget>[
                  Positioned.fill(
                    child: DecoratedBox(
                      decoration: BoxDecoration(
                        border: Border.all(color: colors.schemeBorder),
                      ),
                    ),
                  ),
                  Positioned(
                    left: selectedPart.x * scaleX,
                    top: selectedPart.y * scaleY,
                    width: designWidth * scaleX,
                    height: designHeight * scaleY,
                    child: AnimatedSwitcher(
                      duration: animationDuration,
                      switchInCurve: Curves.easeOut,
                      switchOutCurve: Curves.easeIn,
                      transitionBuilder:
                          (Widget child, Animation<double> animation) {
                            final Animation<double> fade = CurvedAnimation(
                              parent: animation,
                              curve: Curves.easeOut,
                            );
                            final Animation<double> scale =
                                Tween<double>(begin: 0.985, end: 1.0).animate(
                                  CurvedAnimation(
                                    parent: animation,
                                    curve: Curves.easeOutCubic,
                                  ),
                                );
                            return FadeTransition(
                              opacity: fade,
                              child: ScaleTransition(
                                scale: scale,
                                child: child,
                              ),
                            );
                          },
                      child: Transform.rotate(
                        key: ValueKey<String>(selectedPart.id),
                        angle: selectedPart.angle * math.pi / 180,
                        alignment: Alignment.center,
                        child: Transform.scale(
                          scale: selectedPart.z,
                          alignment: Alignment.center,
                          child: SizedBox(
                            width: designWidth * scaleX,
                            height: designHeight * scaleY,
                            child: SvgPicture.asset(
                              _SchemeAssets.overviewAsset(session.template.bodyId),
                              fit: BoxFit.contain,
                            ),
                          ),
                        ),
                      ),
                    ),
                  ),
                  ...selectedPart.points.map((ReportPointTemplate point) {
                    final Offset position = Offset(
                      point.x * scaleX,
                      point.y * scaleY,
                    );
                    final bool isSelected = session.selectedPointId == point.id;
                    final bool isSaved = session.measurements.any(
                      (ReportMeasurementRecord item) => item.pointId == point.id,
                    );
                    return Positioned(
                      left: position.dx - 21,
                      top: position.dy - 21,
                      child: GestureDetector(
                        onTap: () => onPointSelected(point.id),
                        child: _PointBadge(
                          number: point.number,
                          isSelected: isSelected,
                          isSaved: isSaved,
                          darkMode: colors.isDark,
                        ),
                      ),
                    );
                  }),
                ],
              );
            },
          ),
        ),
        const SizedBox(height: 8),
        Text(
          isRussian
              ? 'Сохранено: $savedCount/${selectedPart.points.length}'
              : 'Saved: $savedCount/${selectedPart.points.length}',
          style: TextStyle(
            color: colors.schemeSubtitle,
            fontSize: 13,
            fontWeight: FontWeight.w600,
          ),
        ),
      ],
    );
  }
}

class _SchemeAssets {
  static String overviewAsset(String bodyId) =>
      'assets/report_schemes/${_bodyFile(bodyId)}.svg';

  static double overviewAspectRatio(String bodyId) {
    return switch (bodyId) {
      'coupe' => 1422 / 952,
      'sedan' => 1418 / 938,
      'suv' => 1422 / 943,
      'minivan' => 1421 / 960,
      'microvan' => 1422 / 960,
      'hatchback' => 1422 / 960,
      'liftback' => 1422 / 952,
      'station_wagon' => 1421 / 925,
      'pickup_4_doors' => 1422 / 963,
      'pickup_2_doors' => 1422 / 962,
      'van' => 1422 / 1016,
      'cabriolet' => 1422 / 944,
      _ => 600 / 400,
    };
  }

  static String _bodyFile(String bodyId) {
    return switch (bodyId) {
      'station_wagon' => 'station_wagon',
      'pickup_4_doors' => 'pickup_4_doors',
      'pickup_2_doors' => 'pickup_2_doors',
      _ => bodyId,
    };
  }
}

class _PartTile extends StatelessWidget {
  const _PartTile({
    required this.label,
    required this.savedCount,
    required this.totalCount,
    required this.isSelected,
    required this.colors,
    required this.onTap,
  });

  final String label;
  final int savedCount;
  final int totalCount;
  final bool isSelected;
  final _MeasurementColors colors;
  final VoidCallback onTap;

  @override
  Widget build(BuildContext context) {
    return Material(
      color: isSelected ? colors.tileSelectedBackground : colors.tileBackground,
      borderRadius: BorderRadius.circular(18),
      child: InkWell(
        borderRadius: BorderRadius.circular(18),
        onTap: onTap,
        child: Container(
          padding: const EdgeInsets.symmetric(horizontal: 18, vertical: 20),
          decoration: BoxDecoration(
            borderRadius: BorderRadius.circular(18),
            border: Border.all(color: colors.tileBorder),
          ),
          child: Text(
            '$label ($savedCount/$totalCount)',
            style: TextStyle(
              color: colors.tileText,
              fontSize: 16,
              fontWeight: FontWeight.w700,
            ),
          ),
        ),
      ),
    );
  }
}

class _ActionButton extends StatelessWidget {
  const _ActionButton({
    required this.label,
    required this.filled,
    required this.colors,
    required this.onPressed,
  });

  final String label;
  final bool filled;
  final _MeasurementColors colors;
  final VoidCallback? onPressed;

  @override
  Widget build(BuildContext context) {
    return SizedBox(
      height: 72,
      child: ElevatedButton(
        onPressed: onPressed,
        style: ElevatedButton.styleFrom(
          elevation: 0,
          disabledBackgroundColor: colors.buttonDisabledBackground,
          disabledForegroundColor: colors.buttonDisabledForeground,
          backgroundColor: filled ? colors.buttonFilledBackground : Colors.transparent,
          foregroundColor: filled
              ? colors.buttonFilledForeground
              : colors.buttonOutlineForeground,
          side: BorderSide(
            color: filled ? colors.buttonFilledBackground : colors.buttonOutlineBorder,
            width: 1.3,
          ),
          shape: RoundedRectangleBorder(
            borderRadius: BorderRadius.circular(36),
          ),
          textStyle: const TextStyle(fontSize: 18, fontWeight: FontWeight.w600),
        ),
        child: Text(label),
      ),
    );
  }
}

class _PointBadge extends StatelessWidget {
  const _PointBadge({
    required this.number,
    required this.isSelected,
    required this.isSaved,
    required this.darkMode,
  });

  final int number;
  final bool isSelected;
  final bool isSaved;
  final bool darkMode;

  @override
  Widget build(BuildContext context) {
    Color borderColor = darkMode ? const Color(0xFFE8E1EF) : const Color(0xFF111015);
    Color fillColor = Colors.white;
    Color textColor = const Color(0xFF111015);

    if (isSaved) {
      borderColor = const Color(0xFF20C851);
      fillColor = const Color(0xFFE8FFF0);
    }
    if (isSelected) {
      borderColor = const Color(0xFFE1261C);
      textColor = const Color(0xFFE1261C);
    }

    return Container(
      width: 42,
      height: 42,
      alignment: Alignment.center,
      decoration: BoxDecoration(
        shape: BoxShape.circle,
        color: fillColor,
        border: Border.all(color: borderColor, width: 3),
      ),
      child: Text(
        '$number',
        style: TextStyle(
          color: textColor,
          fontSize: 15,
          fontWeight: FontWeight.w700,
        ),
      ),
    );
  }
}

class _MeasurementColors {
  const _MeasurementColors({
    required this.isDark,
    required this.pageBackground,
    required this.headerColor,
    required this.panelBackground,
    required this.panelBorder,
    required this.primaryText,
    required this.secondaryText,
    required this.valueText,
    required this.schemeBackground,
    required this.schemeBorder,
    required this.schemeTitle,
    required this.schemeSubtitle,
    required this.tileBackground,
    required this.tileSelectedBackground,
    required this.tileBorder,
    required this.tileText,
    required this.buttonFilledBackground,
    required this.buttonFilledForeground,
    required this.buttonOutlineBorder,
    required this.buttonOutlineForeground,
    required this.buttonDisabledBackground,
    required this.buttonDisabledForeground,
  });

  final bool isDark;
  final Color pageBackground;
  final Color headerColor;
  final Color panelBackground;
  final Color panelBorder;
  final Color primaryText;
  final Color secondaryText;
  final Color valueText;
  final Color schemeBackground;
  final Color schemeBorder;
  final Color schemeTitle;
  final Color schemeSubtitle;
  final Color tileBackground;
  final Color tileSelectedBackground;
  final Color tileBorder;
  final Color tileText;
  final Color buttonFilledBackground;
  final Color buttonFilledForeground;
  final Color buttonOutlineBorder;
  final Color buttonOutlineForeground;
  final Color buttonDisabledBackground;
  final Color buttonDisabledForeground;

  static _MeasurementColors of(bool isDark) {
    return isDark
        ? const _MeasurementColors(
            isDark: true,
            pageBackground: Color(0xFF141117),
            headerColor: Colors.white,
            panelBackground: Color(0xFF0E0B11),
            panelBorder: Color(0xFFE7E0EF),
            primaryText: Color(0xFFD8D0DD),
            secondaryText: Color(0xFFA8A1AD),
            valueText: Color(0xFFF2EEF6),
            schemeBackground: Colors.white,
            schemeBorder: Color(0xFFE9E5EC),
            schemeTitle: Color(0xFF111015),
            schemeSubtitle: Color(0xFF6F6974),
            tileBackground: Color(0xFF111015),
            tileSelectedBackground: Color(0xFF2A2A2F),
            tileBorder: Color(0xFFE8E1EF),
            tileText: Color(0xFFD8D1DE),
            buttonFilledBackground: Color(0xFF0E0B11),
            buttonFilledForeground: Colors.white,
            buttonOutlineBorder: Color(0xFFE8E1EF),
            buttonOutlineForeground: Color(0xFFF5F0F7),
            buttonDisabledBackground: Color(0xFF2E2A31),
            buttonDisabledForeground: Color(0xFF85808A),
          )
        : const _MeasurementColors(
            isDark: false,
            pageBackground: Color(0xFFF6F7FA),
            headerColor: Color(0xFF201C24),
            panelBackground: Colors.white,
            panelBorder: Color(0xFFD9DFE8),
            primaryText: Color(0xFF201C24),
            secondaryText: Color(0xFF6C7480),
            valueText: Color(0xFF111015),
            schemeBackground: Colors.white,
            schemeBorder: Color(0xFFDCE3EC),
            schemeTitle: Color(0xFF111015),
            schemeSubtitle: Color(0xFF6F6974),
            tileBackground: Colors.white,
            tileSelectedBackground: Color(0xFFEFF3F8),
            tileBorder: Color(0xFFD9DFE8),
            tileText: Color(0xFF201C24),
            buttonFilledBackground: Color(0xFF1F2937),
            buttonFilledForeground: Colors.white,
            buttonOutlineBorder: Color(0xFFD9DFE8),
            buttonOutlineForeground: Color(0xFF1F2937),
            buttonDisabledBackground: Color(0xFFE7EBF1),
            buttonDisabledForeground: Color(0xFF8A93A0),
          );
  }
}
