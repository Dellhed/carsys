import 'dart:math' as math;

import 'package:flutter/material.dart';
import 'package:flutter_svg/flutter_svg.dart';

import '../app_settings.dart';
import '../models/app_models.dart';

class ReportMeasurementScreen extends StatelessWidget {
  const ReportMeasurementScreen({
    super.key,
    required this.language,
    required this.session,
    required this.isConnected,
    required this.hasLiveMeasurement,
    required this.liveValueLabel,
    required this.liveStatusMessage,
    required this.onPartSelected,
    required this.onPointSelected,
    required this.onCapturePressed,
    required this.onFinishPressed,
    required this.onBackPressed,
  });

  final AppLanguage language;
  final ActiveReportSession session;
  final bool isConnected;
  final bool hasLiveMeasurement;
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

    return ColoredBox(
      color: const Color(0xFF141117),
      child: SafeArea(
        child: Column(
          children: <Widget>[
            _Header(
              title: _isRussian ? '\u0418\u0437\u043c\u0435\u0440\u0435\u043d\u0438\u044f' : 'Measurements',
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
                    liveValueLabel: liveValueLabel,
                    liveStatusMessage: liveStatusMessage,
                    isConnected: isConnected,
                  ),
                  const SizedBox(height: 10),
                  _SchemeCanvas(
                    session: session,
                    selectedPart: selectedPart,
                    onPointSelected: onPointSelected,
                    isRussian: _isRussian,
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
                        onTap: () => onPartSelected(part.id),
                      ),
                    ),
                  ),
                  const SizedBox(height: 8),
                  _ActionButton(
                    label: _isRussian
                        ? '\u0421\u043e\u0445\u0440\u0430\u043d\u0438\u0442\u044c \u0442\u0435\u043a\u0443\u0449\u0435\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435'
                        : 'Save current value',
                    filled: true,
                    onPressed: selectedPart == null ? null : onCapturePressed,
                  ),
                  const SizedBox(height: 12),
                  _ActionButton(
                    label: _isRussian
                        ? '\u0417\u0430\u0432\u0435\u0440\u0448\u0438\u0442\u044c \u043e\u0442\u0447\u0435\u0442'
                        : 'Finish report',
                    filled: false,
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
    required this.onBackPressed,
    required this.onFinishPressed,
  });

  final String title;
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
            icon: const Icon(Icons.arrow_back, color: Colors.white, size: 28),
          ),
          Expanded(
            child: Text(
              title,
              textAlign: TextAlign.center,
              style: const TextStyle(
                color: Color(0xFFD7D2DE),
                fontSize: 20,
                fontWeight: FontWeight.w500,
              ),
            ),
          ),
          IconButton(
            onPressed: onFinishPressed,
            icon: const Icon(Icons.arrow_forward, color: Colors.white, size: 28),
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
    required this.liveValueLabel,
    required this.liveStatusMessage,
    required this.isConnected,
  });

  final bool isRussian;
  final bool hasLiveMeasurement;
  final String liveValueLabel;
  final String liveStatusMessage;
  final bool isConnected;

  @override
  Widget build(BuildContext context) {
    final DateTime now = DateTime.now();
    final String time =
        '${now.hour.toString().padLeft(2, '0')}:${now.minute.toString().padLeft(2, '0')}';
    final _ValueParts liveParts = _splitValue(liveValueLabel);

    return Container(
      padding: const EdgeInsets.fromLTRB(10, 8, 10, 10),
      decoration: BoxDecoration(
        color: const Color(0xFF0E0B11),
        borderRadius: BorderRadius.circular(18),
        border: Border.all(color: const Color(0xFFE7E0EF), width: 1.2),
      ),
      child: Column(
        children: <Widget>[
          Row(
            children: <Widget>[
              const Text(
                '#',
                style: TextStyle(color: Color(0xFFD8D0DD), fontSize: 22),
              ),
              const Spacer(),
              const Icon(Icons.access_time, color: Color(0xFFE7E0EF), size: 20),
              const SizedBox(width: 6),
              Text(
                hasLiveMeasurement ? time : '--:--',
                style: const TextStyle(
                  color: Color(0xFFD8D0DD),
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
                    color: isConnected
                        ? const Color(0xFF76FF86)
                        : const Color(0xFFE7E0EF),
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
                        style: const TextStyle(
                          color: Color(0xFFF2EEF6),
                          fontSize: 34,
                          fontWeight: FontWeight.w700,
                          letterSpacing: 1.2,
                        ),
                      ),
                      if (hasLiveMeasurement)
                        TextSpan(
                          text: liveParts.unit,
                          style: const TextStyle(
                            color: Color(0xFFD8D0DD),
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
                      ? '\u041d\u0415\u0422 \u0414\u0410\u041d\u041d\u042b\u0425 \u0421 \u0422\u041e\u041b\u0429\u0418\u041d\u041e\u041c\u0415\u0420\u0410'
                      : 'NO LIVE DATA FROM GAUGE'),
              style: const TextStyle(
                color: Color(0xFFA8A1AD),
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
    required this.session,
    required this.selectedPart,
    required this.onPointSelected,
    required this.isRussian,
  });

  final ActiveReportSession session;
  final ReportPartTemplate? selectedPart;
  final ValueChanged<String> onPointSelected;
  final bool isRussian;

  @override
  Widget build(BuildContext context) {
    return Container(
      padding: const EdgeInsets.all(10),
      decoration: BoxDecoration(
        color: Colors.white,
        borderRadius: BorderRadius.circular(2),
      ),
      child: selectedPart == null
          ? _BodyOverview(template: session.template)
          : _SelectedPartView(
              session: session,
              selectedPart: selectedPart!,
              onPointSelected: onPointSelected,
              isRussian: isRussian,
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
    required this.onPointSelected,
    required this.isRussian,
  });

  final ActiveReportSession session;
  final ReportPartTemplate selectedPart;
  final ValueChanged<String> onPointSelected;
  final bool isRussian;

  @override
  Widget build(BuildContext context) {
    final int savedCount = session.measurements
        .where((ReportMeasurementRecord item) => item.partId == selectedPart.id)
        .length;
    final Size viewport = _SchemeAssets.previewViewport(session.template.bodyId);

    return Column(
      crossAxisAlignment: CrossAxisAlignment.start,
      children: <Widget>[
        Text(
          selectedPart.label,
          style: const TextStyle(
            color: Color(0xFF111015),
            fontSize: 17,
            fontWeight: FontWeight.w700,
          ),
        ),
        const SizedBox(height: 4),
        Text(
          isRussian
              ? '\u0412\u044b\u0431\u0435\u0440\u0438\u0442\u0435 \u0442\u043e\u0447\u043a\u0443 \u043d\u0430 \u0432\u044b\u0431\u0440\u0430\u043d\u043d\u043e\u0439 \u0434\u0435\u0442\u0430\u043b\u0438'
              : 'Choose a point on the selected part',
          style: const TextStyle(
            color: Color(0xFF6F6974),
            fontSize: 13,
            fontWeight: FontWeight.w500,
          ),
        ),
        const SizedBox(height: 10),
        AspectRatio(
          aspectRatio: viewport.width / viewport.height,
          child: LayoutBuilder(
            builder: (BuildContext context, BoxConstraints constraints) {
              final Rect highlightRect = _highlightRect(
                points: selectedPart.points,
                width: constraints.maxWidth,
                height: constraints.maxHeight,
                viewport: viewport,
              );

              return Stack(
                children: <Widget>[
                  Positioned.fill(
                    child: SvgPicture.asset(
                      _SchemeAssets.previewAsset(session.template.bodyId),
                      fit: BoxFit.contain,
                    ),
                  ),
                  Positioned.fromRect(
                    rect: highlightRect,
                    child: IgnorePointer(
                      child: DecoratedBox(
                        decoration: BoxDecoration(
                          color: const Color(0x2233DD55),
                          borderRadius: BorderRadius.circular(24),
                          border: Border.all(
                            color: const Color(0xFF33DD55),
                            width: 3,
                          ),
                        ),
                      ),
                    ),
                  ),
                  ...selectedPart.points.map((ReportPointTemplate point) {
                    final Offset position = Offset(
                      point.x / viewport.width * constraints.maxWidth,
                      point.y / viewport.height * constraints.maxHeight,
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
              ? '\u0421\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u043e: $savedCount/${selectedPart.points.length}'
              : 'Saved: $savedCount/${selectedPart.points.length}',
          style: const TextStyle(
            color: Color(0xFF6F6974),
            fontSize: 13,
            fontWeight: FontWeight.w600,
          ),
        ),
      ],
    );
  }

  Rect _highlightRect({
    required List<ReportPointTemplate> points,
    required double width,
    required double height,
    required Size viewport,
  }) {
    final double minX = points.map((ReportPointTemplate item) => item.x).reduce(math.min);
    final double maxX = points.map((ReportPointTemplate item) => item.x).reduce(math.max);
    final double minY = points.map((ReportPointTemplate item) => item.y).reduce(math.min);
    final double maxY = points.map((ReportPointTemplate item) => item.y).reduce(math.max);
    const double padding = 28;

    return Rect.fromLTRB(
      math.max(0, minX / viewport.width * width - padding),
      math.max(0, minY / viewport.height * height - padding),
      math.min(width, maxX / viewport.width * width + padding),
      math.min(height, maxY / viewport.height * height + padding),
    );
  }
}

class _SchemeAssets {
  static String overviewAsset(String bodyId) =>
      'assets/report_schemes/${_bodyFile(bodyId)}.svg';

  static String previewAsset(String bodyId) =>
      'assets/report_schemes/${_bodyFile(bodyId)}_pr.svg';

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

  static Size previewViewport(String bodyId) {
    return switch (bodyId) {
      'cabriolet' => const Size(600, 401),
      'coupe' => const Size(600, 404),
      'hatchback' => const Size(600, 430),
      'liftback' => const Size(600, 401),
      'microvan' => const Size(600, 417),
      'minivan' => const Size(600, 406),
      'pickup_2_doors' => const Size(600, 407),
      'pickup_4_doors' => const Size(600, 407),
      'sedan' => const Size(600, 398),
      'station_wagon' => const Size(600, 391),
      'suv' => const Size(600, 398),
      'van' => const Size(600, 430),
      _ => const Size(600, 400),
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
    required this.onTap,
  });

  final String label;
  final int savedCount;
  final int totalCount;
  final bool isSelected;
  final VoidCallback onTap;

  @override
  Widget build(BuildContext context) {
    return Material(
      color: isSelected ? const Color(0xFF2A2A2F) : const Color(0xFF111015),
      borderRadius: BorderRadius.circular(18),
      child: InkWell(
        borderRadius: BorderRadius.circular(18),
        onTap: onTap,
        child: Container(
          padding: const EdgeInsets.symmetric(horizontal: 18, vertical: 20),
          decoration: BoxDecoration(
            borderRadius: BorderRadius.circular(18),
            border: Border.all(color: const Color(0xFFE8E1EF), width: 1),
          ),
          child: Text(
            '$label ($savedCount/$totalCount)',
            style: const TextStyle(
              color: Color(0xFFD8D1DE),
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
    required this.onPressed,
  });

  final String label;
  final bool filled;
  final VoidCallback? onPressed;

  @override
  Widget build(BuildContext context) {
    return SizedBox(
      height: 72,
      child: ElevatedButton(
        onPressed: onPressed,
        style: ElevatedButton.styleFrom(
          elevation: 0,
          disabledBackgroundColor: const Color(0xFF2E2A31),
          disabledForegroundColor: const Color(0xFF85808A),
          backgroundColor: filled ? const Color(0xFF0E0B11) : Colors.transparent,
          foregroundColor: filled ? Colors.white : const Color(0xFFF5F0F7),
          side: BorderSide(
            color: filled ? const Color(0xFF0E0B11) : const Color(0xFFE8E1EF),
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
  });

  final int number;
  final bool isSelected;
  final bool isSaved;

  @override
  Widget build(BuildContext context) {
    Color borderColor = const Color(0xFF111015);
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
