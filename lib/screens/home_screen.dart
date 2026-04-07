import 'package:flutter/material.dart';

import '../app_settings.dart';
import '../models/app_models.dart';

enum HomeScreenState {
  connecting,
  connected,
  disconnected,
}

class HomeScreen extends StatelessWidget {
  const HomeScreen({
    super.key,
    required this.state,
    required this.language,
    required this.unitLabel,
    required this.displayInMillimeters,
    required this.showStatistics,
    required this.deviceSnapshot,
    this.measurement,
    this.measurements = const <MeasurementData>[],
    this.onConnectPressed,
    this.onActionPressed,
    this.onDeleteMeasurement,
  });

  final HomeScreenState state;
  final AppLanguage language;
  final String unitLabel;
  final bool displayInMillimeters;
  final bool showStatistics;
  final DeviceSnapshot deviceSnapshot;
  final MeasurementData? measurement;
  final List<MeasurementData> measurements;
  final VoidCallback? onConnectPressed;
  final VoidCallback? onActionPressed;
  final ValueChanged<int>? onDeleteMeasurement;

  @override
  Widget build(BuildContext context) {
    final AppStrings strings = AppStrings.of(language);
    final ThemeData theme = Theme.of(context);
    final bool isDark = theme.brightness == Brightness.dark;

    final String valueText = switch (state) {
      HomeScreenState.connected =>
        measurement?.formatValue(displayInMillimeters) ?? '0.000',
      HomeScreenState.connecting => '0.000',
      HomeScreenState.disconnected => '- - - -',
    };

    final String metalTypeText = switch (state) {
      HomeScreenState.connected => measurement?.metalType ?? strings.homeMetalType,
      HomeScreenState.connecting || HomeScreenState.disconnected => strings.homeMetalType,
    };

    final String unitText = switch (state) {
      HomeScreenState.disconnected => strings.homeUnitMkm,
      HomeScreenState.connecting || HomeScreenState.connected => unitLabel,
    };

    final Color textColor = theme.colorScheme.onSurface;
    final Color mutedColor =
        isDark ? const Color(0xFF7F8792) : const Color(0xFFB0B7C3);

    return SafeArea(
      bottom: false,
      child: ColoredBox(
        color: theme.colorScheme.surface,
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: <Widget>[
            const SizedBox(height: 26),
            Padding(
              padding: const EdgeInsets.symmetric(horizontal: 18),
              child: _TopStatusRow(
                state: state,
                title: strings.homeAuto,
                mutedColor: mutedColor,
                activeColor: textColor,
                deviceSnapshot: deviceSnapshot,
              ),
            ),
            const SizedBox(height: 26),
            Center(
              child: Text(
                valueText,
                style: TextStyle(
                  color: textColor,
                  fontSize: 84,
                  height: 1,
                  fontWeight: FontWeight.w500,
                  letterSpacing: -3,
                ),
              ),
            ),
            const SizedBox(height: 36),
            Padding(
              padding: const EdgeInsets.symmetric(horizontal: 18),
              child: Row(
                children: <Widget>[
                  Expanded(
                    child: Text(
                      metalTypeText,
                      style: TextStyle(
                        color: state == HomeScreenState.disconnected
                            ? mutedColor
                            : textColor,
                        fontSize: 15,
                        fontWeight: FontWeight.w700,
                        letterSpacing: 0.8,
                      ),
                    ),
                  ),
                  const SizedBox(width: 12),
                  Text(
                    unitText,
                    style: TextStyle(
                      color: state == HomeScreenState.disconnected
                          ? mutedColor
                          : textColor,
                      fontSize: 15,
                      fontWeight: FontWeight.w700,
                      letterSpacing: 0.8,
                    ),
                  ),
                ],
              ),
            ),
            const SizedBox(height: 14),
            Divider(
              color: theme.dividerColor,
              thickness: 1,
              height: 1,
            ),
            Expanded(
              child: switch (state) {
                HomeScreenState.connecting => ColoredBox(
                    color: theme.colorScheme.surface,
                    child: _ConnectingContent(
                      isDark: isDark,
                      isEnglish: strings.isEnglish,
                    ),
                  ),
                HomeScreenState.connected => _MeasurementContent(
                    data: measurement!,
                    measurements: measurements,
                    strings: strings,
                    isDark: isDark,
                    unitLabel: unitLabel,
                    displayInMillimeters: displayInMillimeters,
                    showStatistics: showStatistics,
                    onActionPressed: onActionPressed,
                    onDeleteMeasurement: onDeleteMeasurement,
                  ),
                HomeScreenState.disconnected => _DisconnectedContent(
                    strings: strings,
                    isDark: isDark,
                    onConnectPressed: onConnectPressed,
                  ),
              },
            ),
          ],
        ),
      ),
    );
  }
}

class MeasurementData {
  const MeasurementData({
    required this.microns,
    required this.metalType,
    required this.warning,
    required this.timestamp,
    required this.date,
    required this.itemTitle,
    required this.itemSubtitle,
    required this.inRangeMessage,
    required this.criticalMessage,
  });

  final int microns;
  final String metalType;
  final String warning;
  final String timestamp;
  final String date;
  final String itemTitle;
  final String itemSubtitle;
  final String inRangeMessage;
  final String criticalMessage;

  double get micronsValue => microns.toDouble();

  String formatValue(bool displayInMillimeters) {
    if (displayInMillimeters) {
      return (microns / 1000).toStringAsFixed(3);
    }
    return microns.toString();
  }

  _MeasurementZone get _zone {
    if (micronsValue <= 180) {
      return _MeasurementZone.green;
    }
    if (micronsValue <= 500) {
      return _MeasurementZone.yellow;
    }
    return _MeasurementZone.red;
  }

  String get statusMessage {
    return switch (_zone) {
      _MeasurementZone.green => inRangeMessage,
      _MeasurementZone.yellow => warning,
      _MeasurementZone.red => criticalMessage,
    };
  }

  Color get statusBackgroundColor {
    return switch (_zone) {
      _MeasurementZone.green => const Color(0xFF1EDC2D),
      _MeasurementZone.yellow => const Color(0xFFFFD200),
      _MeasurementZone.red => const Color(0xFFFF0000),
    };
  }

  Color get statusForegroundColor {
    return switch (_zone) {
      _MeasurementZone.red => Colors.white,
      _MeasurementZone.green || _MeasurementZone.yellow => const Color(0xFF111111),
    };
  }
}

enum _MeasurementZone {
  green,
  yellow,
  red,
}

class _TopStatusRow extends StatelessWidget {
  const _TopStatusRow({
    required this.state,
    required this.title,
    required this.mutedColor,
    required this.activeColor,
    required this.deviceSnapshot,
  });

  final HomeScreenState state;
  final String title;
  final Color mutedColor;
  final Color activeColor;
  final DeviceSnapshot deviceSnapshot;

  @override
  Widget build(BuildContext context) {
    final Color connectionColor =
        state == HomeScreenState.connected ? activeColor : mutedColor;

    return Row(
      children: <Widget>[
        Text(
          title,
          style: TextStyle(
            color: connectionColor,
            fontSize: 18,
            fontWeight: FontWeight.w700,
            letterSpacing: 0.6,
          ),
        ),
        const Spacer(),
        const _TopStatusIcon(icon: Icons.repeat),
        const SizedBox(width: 10),
        const _TopStatusIcon(icon: Icons.directions_run),
        const SizedBox(width: 10),
        const _TopStatusIcon(icon: Icons.wb_sunny_outlined),
        const SizedBox(width: 10),
        _TopStatusIcon(icon: Icons.bluetooth, color: connectionColor),
        const SizedBox(width: 8),
        Text(
          deviceSnapshot.serialNumber,
          style: TextStyle(
            color: connectionColor,
            fontSize: 14,
            fontWeight: FontWeight.w600,
          ),
        ),
        const SizedBox(width: 10),
        _TopStatusIcon(icon: Icons.battery_std, color: connectionColor),
        const SizedBox(width: 4),
        Text(
          deviceSnapshot.batteryVoltage,
          style: TextStyle(
            color: connectionColor,
            fontSize: 14,
            fontWeight: FontWeight.w600,
          ),
        ),
      ],
    );
  }
}

class _DisconnectedContent extends StatelessWidget {
  const _DisconnectedContent({
    required this.strings,
    required this.isDark,
    required this.onConnectPressed,
  });

  final AppStrings strings;
  final bool isDark;
  final VoidCallback? onConnectPressed;

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);
    final Color textColor = theme.colorScheme.onSurface;
    final Color secondaryText =
        isDark ? const Color(0xFF96A0AD) : const Color(0xFF8D8D94);
    final Color borderColor =
        isDark ? const Color(0xFF2D3640) : const Color(0xFFE2E8F0);
    final Color cardColor =
        isDark ? const Color(0xFF1B2027) : Colors.white;

    return ColoredBox(
      color: theme.colorScheme.surface,
      child: Column(
        children: <Widget>[
          Container(
            width: double.infinity,
            padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 44),
            color: theme.colorScheme.surface,
            child: Column(
              children: <Widget>[
                Text(
                  strings.homeDisconnected,
                  textAlign: TextAlign.center,
                  style: TextStyle(
                    color: textColor,
                    fontSize: 16,
                    fontWeight: FontWeight.w800,
                    letterSpacing: 0.4,
                  ),
                ),
                const SizedBox(height: 28),
                SizedBox(
                  width: 184,
                  height: 46,
                  child: FilledButton(
                    onPressed: onConnectPressed,
                    style: FilledButton.styleFrom(
                      backgroundColor: cardColor,
                      foregroundColor: textColor,
                      elevation: 0,
                      shape: RoundedRectangleBorder(
                        borderRadius: BorderRadius.circular(14),
                        side: BorderSide(color: borderColor),
                      ),
                    ),
                    child: Text(
                      strings.homeConnect,
                      maxLines: 1,
                      softWrap: false,
                      style: const TextStyle(
                        fontSize: 15,
                        fontWeight: FontWeight.w800,
                        letterSpacing: 0.6,
                      ),
                    ),
                  ),
                ),
              ],
            ),
          ),
          Divider(
            color: borderColor,
            height: 1,
            thickness: 1,
          ),
          Expanded(
            child: Padding(
              padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 22),
              child: Column(
                children: <Widget>[
                  Text(
                    strings.homeHowToConnect,
                    textAlign: TextAlign.center,
                    style: TextStyle(
                      color: textColor,
                      fontSize: 16,
                      fontWeight: FontWeight.w800,
                    ),
                  ),
                  const SizedBox(height: 12),
                  Text(
                    strings.homeConnectStep1,
                    textAlign: TextAlign.center,
                    style: TextStyle(
                      color: secondaryText,
                      fontSize: 16,
                      height: 1.2,
                      fontWeight: FontWeight.w500,
                    ),
                  ),
                  const SizedBox(height: 14),
                  Text(
                    strings.homeConnectStep2,
                    textAlign: TextAlign.center,
                    style: TextStyle(
                      color: secondaryText,
                      fontSize: 16,
                      height: 1.2,
                      fontWeight: FontWeight.w500,
                    ),
                  ),
                  const SizedBox(height: 14),
                  Text(
                    strings.homeConnectStep3,
                    textAlign: TextAlign.center,
                    style: TextStyle(
                      color: secondaryText,
                      fontSize: 16,
                      height: 1.2,
                      fontWeight: FontWeight.w500,
                    ),
                  ),
                ],
              ),
            ),
          ),
        ],
      ),
    );
  }
}

class _ConnectingContent extends StatelessWidget {
  const _ConnectingContent({
    required this.isDark,
    required this.isEnglish,
  });

  final bool isDark;
  final bool isEnglish;

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);
    final Color textColor = theme.colorScheme.onSurface;
    final Color secondaryText =
        isDark ? const Color(0xFF96A0AD) : const Color(0xFF6B7280);

    return Center(
      child: Padding(
        padding: const EdgeInsets.symmetric(horizontal: 32),
        child: Column(
          mainAxisSize: MainAxisSize.min,
          children: <Widget>[
            SizedBox(
              width: 44,
              height: 44,
              child: CircularProgressIndicator(
                strokeWidth: 3.2,
                color: textColor,
              ),
            ),
            const SizedBox(height: 18),
            Text(
              isEnglish ? 'CONNECTING...' : 'ПОДКЛЮЧЕНИЕ...',
              textAlign: TextAlign.center,
              style: TextStyle(
                color: textColor,
                fontSize: 18,
                fontWeight: FontWeight.w800,
                letterSpacing: 0.4,
              ),
            ),
            const SizedBox(height: 10),
            Text(
              isEnglish
                  ? 'Scanning for the gauge and establishing a Bluetooth connection.'
                  : 'Ищем толщиномер и устанавливаем Bluetooth-соединение.',
              textAlign: TextAlign.center,
              style: TextStyle(
                color: secondaryText,
                fontSize: 14,
                fontWeight: FontWeight.w600,
                height: 1.3,
              ),
            ),
          ],
        ),
      ),
    );
  }
}

class _MeasurementContent extends StatelessWidget {
  const _MeasurementContent({
    required this.data,
    required this.measurements,
    required this.strings,
    required this.isDark,
    required this.unitLabel,
    required this.displayInMillimeters,
    required this.showStatistics,
    this.onActionPressed,
    this.onDeleteMeasurement,
  });

  final MeasurementData data;
  final List<MeasurementData> measurements;
  final AppStrings strings;
  final bool isDark;
  final String unitLabel;
  final bool displayInMillimeters;
  final bool showStatistics;
  final VoidCallback? onActionPressed;
  final ValueChanged<int>? onDeleteMeasurement;

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);
    final Color textColor = theme.colorScheme.onSurface;
    final Color borderColor =
        isDark ? const Color(0xFF2D3640) : const Color(0xFFE4E7EC);

    return ColoredBox(
      color: theme.colorScheme.surface,
      child: Column(
        children: <Widget>[
          Container(
            width: double.infinity,
            color: data.statusBackgroundColor,
            padding: const EdgeInsets.symmetric(horizontal: 12, vertical: 8),
            child: Row(
              children: <Widget>[
                Icon(
                  Icons.warning_amber_rounded,
                  size: 18,
                  color: data.statusForegroundColor,
                ),
                const SizedBox(width: 8),
                Expanded(
                  child: Text(
                    data.statusMessage,
                    style: TextStyle(
                      fontSize: 12,
                      fontWeight: FontWeight.w700,
                      color: data.statusForegroundColor,
                    ),
                  ),
                ),
              ],
            ),
          ),
          const SizedBox(height: 6),
          Padding(
            padding: const EdgeInsets.symmetric(horizontal: 12),
            child: _ScaleSection(data: data, isDark: isDark),
          ),
          if (showStatistics) ...<Widget>[
            const SizedBox(height: 12),
            Padding(
              padding: const EdgeInsets.symmetric(horizontal: 12),
              child: _StatisticsCard(
                strings: strings,
                measurements: measurements,
                unitLabel: unitLabel,
                displayInMillimeters: displayInMillimeters,
                isDark: isDark,
              ),
            ),
          ],
          const SizedBox(height: 8),
          Padding(
            padding: const EdgeInsets.symmetric(horizontal: 12),
            child: Row(
              children: <Widget>[
                Expanded(
                  child: OutlinedButton(
                    onPressed: onActionPressed ?? () {},
                    style: OutlinedButton.styleFrom(
                      foregroundColor: textColor,
                      minimumSize: const Size.fromHeight(42),
                      side: BorderSide(color: borderColor),
                      shape: RoundedRectangleBorder(
                        borderRadius: BorderRadius.circular(10),
                      ),
                    ),
                    child: Row(
                      mainAxisAlignment: MainAxisAlignment.center,
                      children: <Widget>[
                        Text(
                          strings.homeSort,
                          style: const TextStyle(fontWeight: FontWeight.w600),
                        ),
                        const SizedBox(width: 8),
                        const Icon(Icons.expand_less, size: 18),
                      ],
                    ),
                  ),
                ),
                const SizedBox(width: 12),
                Expanded(
                  child: OutlinedButton(
                    onPressed: () {},
                    style: OutlinedButton.styleFrom(
                      foregroundColor: textColor,
                      minimumSize: const Size.fromHeight(42),
                      side: BorderSide(color: borderColor),
                      shape: RoundedRectangleBorder(
                        borderRadius: BorderRadius.circular(10),
                      ),
                    ),
                    child: Row(
                      mainAxisAlignment: MainAxisAlignment.center,
                      children: <Widget>[
                        Text(
                          strings.homeAction,
                          style: const TextStyle(fontWeight: FontWeight.w600),
                        ),
                        const SizedBox(width: 8),
                        const Icon(Icons.more_vert, size: 18),
                      ],
                    ),
                  ),
                ),
              ],
            ),
          ),
          const SizedBox(height: 10),
          Expanded(
            child: measurements.isEmpty
                ? _EmptyMeasurements(strings: strings, isDark: isDark)
                : ListView(
                    padding: const EdgeInsets.symmetric(horizontal: 10),
                    children: <Widget>[
                      for (int index = 0; index < measurements.length; index++) ...<Widget>[
                        _SwipeableMeasurementCard(
                          indexLabel: '#${index + 1}',
                          data: measurements[index],
                          isDark: isDark,
                          unitLabel: unitLabel,
                          displayInMillimeters: displayInMillimeters,
                          onDelete: onDeleteMeasurement == null
                              ? null
                              : () => onDeleteMeasurement!(index),
                        ),
                        if (index != measurements.length - 1)
                          const SizedBox(height: 10),
                      ],
                    ],
                  ),
          ),
        ],
      ),
    );
  }
}

class _StatisticsCard extends StatelessWidget {
  const _StatisticsCard({
    required this.strings,
    required this.measurements,
    required this.unitLabel,
    required this.displayInMillimeters,
    required this.isDark,
  });

  final AppStrings strings;
  final List<MeasurementData> measurements;
  final String unitLabel;
  final bool displayInMillimeters;
  final bool isDark;

  List<double> get _values => measurements
      .map((MeasurementData item) => item.micronsValue)
      .toList(growable: false);

  String _format(double value) {
    if (displayInMillimeters) {
      return (value / 1000).toStringAsFixed(3);
    }
    return value.round().toString();
  }

  @override
  Widget build(BuildContext context) {
    final Color borderColor =
        isDark ? const Color(0xFF2D3640) : const Color(0xFFE4E7EC);
    final Color cardColor =
        isDark ? const Color(0xFF1B2027) : Colors.white;
    final Color titleColor =
        isDark ? const Color(0xFF96A0AD) : const Color(0xFF6B7280);
    final Color valueColor =
        isDark ? const Color(0xFFF5F7FA) : const Color(0xFF111111);
    final double min =
        _values.isEmpty ? 0 : _values.reduce((double a, double b) => a < b ? a : b);
    final double max =
        _values.isEmpty ? 0 : _values.reduce((double a, double b) => a > b ? a : b);
    final double avg =
        _values.isEmpty ? 0 : _values.reduce((double a, double b) => a + b) / _values.length;

    return Container(
      padding: const EdgeInsets.all(12),
      decoration: BoxDecoration(
        color: cardColor,
        borderRadius: BorderRadius.circular(14),
        border: Border.all(color: borderColor),
      ),
      child: Row(
        children: <Widget>[
          Expanded(
            child: _StatItem(
              title: strings.homeMinimum,
              value: measurements.isEmpty ? '-' : _format(min),
              unitLabel: unitLabel,
              titleColor: titleColor,
              valueColor: valueColor,
            ),
          ),
          Expanded(
            child: _StatItem(
              title: strings.homeAverage,
              value: measurements.isEmpty ? '-' : _format(avg),
              unitLabel: unitLabel,
              titleColor: titleColor,
              valueColor: valueColor,
            ),
          ),
          Expanded(
            child: _StatItem(
              title: strings.homeMaximum,
              value: measurements.isEmpty ? '-' : _format(max),
              unitLabel: unitLabel,
              titleColor: titleColor,
              valueColor: valueColor,
            ),
          ),
        ],
      ),
    );
  }
}

class _StatItem extends StatelessWidget {
  const _StatItem({
    required this.title,
    required this.value,
    required this.unitLabel,
    required this.titleColor,
    required this.valueColor,
  });

  final String title;
  final String value;
  final String unitLabel;
  final Color titleColor;
  final Color valueColor;

  @override
  Widget build(BuildContext context) {
    return Column(
      children: <Widget>[
        Text(
          title,
          style: TextStyle(
            color: titleColor,
            fontSize: 12,
            fontWeight: FontWeight.w700,
          ),
        ),
        const SizedBox(height: 6),
        Text(
          value == '-' ? value : '$value $unitLabel',
          textAlign: TextAlign.center,
          style: TextStyle(
            color: valueColor,
            fontSize: 14,
            fontWeight: FontWeight.w800,
          ),
        ),
      ],
    );
  }
}

class _EmptyMeasurements extends StatelessWidget {
  const _EmptyMeasurements({
    required this.strings,
    required this.isDark,
  });

  final AppStrings strings;
  final bool isDark;

  @override
  Widget build(BuildContext context) {
    return Center(
      child: Padding(
        padding: const EdgeInsets.symmetric(horizontal: 28),
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: <Widget>[
            Icon(
              Icons.analytics_outlined,
              size: 36,
              color: isDark ? const Color(0xFF96A0AD) : const Color(0xFF94A3B8),
            ),
            const SizedBox(height: 12),
            Text(
              strings.homeNoMeasurements,
              textAlign: TextAlign.center,
              style: TextStyle(
                color: isDark ? const Color(0xFFF5F7FA) : const Color(0xFF111111),
                fontSize: 18,
                fontWeight: FontWeight.w800,
              ),
            ),
            const SizedBox(height: 8),
            Text(
              strings.homeNoMeasurementsHint,
              textAlign: TextAlign.center,
              style: TextStyle(
                color: isDark ? const Color(0xFF96A0AD) : const Color(0xFF6B7280),
                fontSize: 14,
                fontWeight: FontWeight.w600,
              ),
            ),
          ],
        ),
      ),
    );
  }
}

class _ScaleSection extends StatelessWidget {
  const _ScaleSection({
    required this.data,
    required this.isDark,
  });

  final MeasurementData data;
  final bool isDark;

  static const double _dividerTotalWidth = 9;
  static const double _greenFlex = 30;
  static const double _yellowFlex = 18;
  static const double _redFlex = 52;
  static const double _totalFlex = _greenFlex + _yellowFlex + _redFlex;

  double _segmentPortion() {
    final double value = data.micronsValue.clamp(0, 1000);

    if (value <= 180) {
      return (value / 180) * (_greenFlex / _totalFlex);
    }
    if (value <= 500) {
      final double greenPortion = _greenFlex / _totalFlex;
      final double yellowPortion = _yellowFlex / _totalFlex;
      return greenPortion + ((value - 180) / 320) * yellowPortion;
    }

    final double beforeRedPortion = (_greenFlex + _yellowFlex) / _totalFlex;
    final double redPortion = _redFlex / _totalFlex;
    return beforeRedPortion + ((value - 500) / 500) * redPortion;
  }

  double _dividerOffset() {
    final double value = data.micronsValue;

    if (value <= 180) {
      return 0;
    }
    if (value <= 500) {
      return _dividerTotalWidth;
    }
    return _dividerTotalWidth * 2;
  }

  @override
  Widget build(BuildContext context) {
    final Color labelColor =
        isDark ? const Color(0xFF96A0AD) : const Color(0xFF6B7280);

    return Column(
      children: <Widget>[
        LayoutBuilder(
          builder: (BuildContext context, BoxConstraints constraints) {
            final double totalDividerWidth = _dividerTotalWidth * 2;
            final double segmentsWidth =
                (constraints.maxWidth - totalDividerWidth).clamp(0, double.infinity);
            final double arrowCenter =
                (segmentsWidth * _segmentPortion()) + _dividerOffset();
            final double arrowLeft = (arrowCenter - 19).clamp(
              0,
              (constraints.maxWidth - 38).clamp(0, double.infinity),
            );

            return SizedBox(
              height: 38,
              child: Stack(
                children: <Widget>[
                  Positioned(
                    left: arrowLeft,
                    child: Icon(
                      Icons.arrow_drop_down,
                      color:
                          isDark ? const Color(0xFF6A6A6A) : const Color(0xFFE3DDCC),
                      size: 38,
                    ),
                  ),
                ],
              ),
            );
          },
        ),
        SizedBox(
          height: 14,
          child: Row(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: const <Widget>[
              _ScaleBarSegment(color: Color(0xFF1EDC2D), flex: 30),
              _ScaleDivider(),
              _ScaleBarSegment(color: Color(0xFFFFD200), flex: 18),
              _ScaleDivider(),
              _ScaleBarSegment(color: Color(0xFFFF0000), flex: 52),
            ],
          ),
        ),
        const SizedBox(height: 6),
        DefaultTextStyle(
          style: TextStyle(
            color: labelColor,
            fontSize: 18,
            fontWeight: FontWeight.w500,
          ),
          child: Row(
            children: <Widget>[
              const Expanded(
                flex: 30,
                child: Stack(
                  clipBehavior: Clip.none,
                  children: <Widget>[
                    Align(
                      alignment: Alignment.centerLeft,
                      child: Text('0'),
                    ),
                    Align(
                      alignment: Alignment.centerRight,
                      child: Text('180'),
                    ),
                  ],
                ),
              ),
              const SizedBox(width: _dividerTotalWidth),
              const Expanded(
                flex: 18,
                child: SizedBox.shrink(),
              ),
              const SizedBox(width: _dividerTotalWidth),
              const Expanded(
                flex: 52,
                child: Align(
                  alignment: Alignment.centerLeft,
                  child: Text('500'),
                ),
              ),
            ],
          ),
        ),
      ],
    );
  }
}

class _SwipeableMeasurementCard extends StatefulWidget {
  const _SwipeableMeasurementCard({
    required this.indexLabel,
    required this.data,
    required this.isDark,
    required this.unitLabel,
    required this.displayInMillimeters,
    this.onDelete,
  });

  final String indexLabel;
  final MeasurementData data;
  final bool isDark;
  final String unitLabel;
  final bool displayInMillimeters;
  final VoidCallback? onDelete;

  @override
  State<_SwipeableMeasurementCard> createState() =>
      _SwipeableMeasurementCardState();
}

class _SwipeableMeasurementCardState extends State<_SwipeableMeasurementCard> {
  static const double _deleteActionWidth = 60;
  double _dragOffset = 0;

  void _onHorizontalDragUpdate(DragUpdateDetails details) {
    setState(() {
      _dragOffset = (_dragOffset + details.delta.dx).clamp(
        -_deleteActionWidth,
        0,
      );
    });
  }

  void _onHorizontalDragEnd(DragEndDetails details) {
    final double velocity = details.primaryVelocity ?? 0;
    final bool shouldOpen =
        velocity < -250 || _dragOffset.abs() > _deleteActionWidth / 2;

    setState(() {
      _dragOffset = shouldOpen ? -_deleteActionWidth : 0;
    });
  }

  @override
  Widget build(BuildContext context) {
    final Color borderColor =
        widget.isDark ? const Color(0xFF2D3640) : const Color(0xFFE1E6EF);
    final Color cardColor =
        widget.isDark ? const Color(0xFF1B2027) : Colors.white;
    final Color secondaryText =
        widget.isDark ? const Color(0xFF96A0AD) : const Color(0xFF6B7280);
    final Color mainText =
        widget.isDark ? const Color(0xFFF5F7FA) : const Color(0xFF111111);

    return SizedBox(
      height: 88,
      child: Stack(
        children: <Widget>[
          Positioned.fill(
            child: Align(
              alignment: Alignment.centerRight,
              child: Container(
                width: 52,
                height: 56,
                decoration: BoxDecoration(
                  color: cardColor,
                  border: Border.all(color: borderColor),
                  borderRadius: BorderRadius.circular(14),
                ),
                child: IconButton(
                  onPressed: widget.onDelete,
                  padding: EdgeInsets.zero,
                  icon: Icon(
                    Icons.delete_outline,
                    color: mainText,
                  ),
                ),
              ),
            ),
          ),
          AnimatedContainer(
            duration: const Duration(milliseconds: 180),
            curve: Curves.easeOut,
            transform: Matrix4.translationValues(_dragOffset, 0, 0),
            child: GestureDetector(
              behavior: HitTestBehavior.opaque,
              onHorizontalDragUpdate: _onHorizontalDragUpdate,
              onHorizontalDragEnd: _onHorizontalDragEnd,
              child: Container(
                padding:
                    const EdgeInsets.symmetric(horizontal: 12, vertical: 10),
                decoration: BoxDecoration(
                  color: cardColor,
                  border: Border.all(color: borderColor),
                  borderRadius: BorderRadius.circular(14),
                ),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: <Widget>[
                    Row(
                      children: <Widget>[
                        Text(
                          widget.indexLabel,
                          style: TextStyle(
                            color: secondaryText,
                            fontWeight: FontWeight.w600,
                          ),
                        ),
                        const Spacer(),
                        Icon(
                          Icons.access_time,
                          size: 16,
                          color: secondaryText,
                        ),
                        const SizedBox(width: 4),
                        Text(
                          '${widget.data.timestamp}  ${widget.data.date}',
                          style: TextStyle(
                            color: secondaryText,
                            fontWeight: FontWeight.w600,
                          ),
                        ),
                      ],
                    ),
                    const SizedBox(height: 8),
                    Row(
                      children: <Widget>[
                        Container(
                          width: 22,
                          height: 22,
                          decoration: const BoxDecoration(
                            color: Color(0xFF20E118),
                            shape: BoxShape.circle,
                          ),
                        ),
                        const SizedBox(width: 10),
                        Text(
                          widget.data.formatValue(widget.displayInMillimeters),
                          style: TextStyle(
                            fontSize: 18,
                            fontWeight: FontWeight.w700,
                            color: mainText,
                          ),
                        ),
                        const SizedBox(width: 4),
                        Text(
                          widget.unitLabel,
                          style: TextStyle(
                            fontSize: 14,
                            fontWeight: FontWeight.w700,
                            color: mainText,
                          ),
                        ),
                        const SizedBox(width: 12),
                        Expanded(
                          child: Align(
                            alignment: Alignment.centerRight,
                            child: Column(
                              crossAxisAlignment: CrossAxisAlignment.center,
                              children: <Widget>[
                                Text(
                                  widget.data.itemTitle,
                                  textAlign: TextAlign.center,
                                  style: TextStyle(
                                    fontSize: 12,
                                    fontWeight: FontWeight.w800,
                                    color: mainText,
                                  ),
                                ),
                                Text(
                                  widget.data.itemSubtitle,
                                  textAlign: TextAlign.center,
                                  style: TextStyle(
                                    fontSize: 12,
                                    fontWeight: FontWeight.w800,
                                    color: mainText,
                                  ),
                                ),
                              ],
                            ),
                          ),
                        ),
                      ],
                    ),
                  ],
                ),
              ),
            ),
          ),
        ],
      ),
    );
  }
}

class _ScaleBarSegment extends StatelessWidget {
  const _ScaleBarSegment({
    required this.color,
    required this.flex,
  });

  final Color color;
  final int flex;

  @override
  Widget build(BuildContext context) {
    return Expanded(
      flex: flex,
      child: SizedBox(
        height: 8,
        child: Container(
          decoration: BoxDecoration(
            color: color,
            borderRadius: BorderRadius.circular(8),
          ),
        ),
      ),
    );
  }
}

class _ScaleDivider extends StatelessWidget {
  const _ScaleDivider();

  @override
  Widget build(BuildContext context) {
    return Container(
      width: 3,
      height: 14,
      margin: const EdgeInsets.symmetric(horizontal: 3),
      decoration: BoxDecoration(
        color: const Color(0xFFD4D4D8),
        borderRadius: BorderRadius.circular(2),
      ),
    );
  }
}

class _TopStatusIcon extends StatelessWidget {
  const _TopStatusIcon({
    required this.icon,
    this.color = const Color(0xFFB0B7C3),
  });

  final IconData icon;
  final Color color;

  @override
  Widget build(BuildContext context) {
    return Icon(
      icon,
      color: color,
      size: 18,
    );
  }
}
