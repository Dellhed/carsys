import 'dart:math' as math;

import 'package:flutter/material.dart';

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

  bool get _isEnglish => language == AppLanguage.english;

  String get _title => _isEnglish ? 'Measuring report' : 'Замер по отчету';
  String get _schemaTitle => _isEnglish ? 'Body scheme' : 'Схема кузова';
  String get _pointsTitle => _isEnglish ? 'Measurement points' : 'Точки замера';
  String get _savePoint => _isEnglish ? 'Save current value' : 'Сохранить текущее значение';
  String get _finish => _isEnglish ? 'Finish report' : 'Завершить отчет';
  String get _noMeasurement => _isEnglish ? 'No live value from gauge' : 'Нет текущего значения с толщиномера';
  String get _notConnected => _isEnglish ? 'Thickness gauge is not connected' : 'Толщиномер не подключен';
  String get _vehicle => _isEnglish ? 'Vehicle' : 'Автомобиль';
  String get _company => _isEnglish ? 'Company' : 'Компания';
  String get _expert => _isEnglish ? 'Expert' : 'Эксперт';
  String get _recorded => _isEnglish ? 'Recorded' : 'Сохранено';
  String get _choosePoint => _isEnglish ? 'Choose a point on the selected part' : 'Выберите точку на выбранной детали';
  String get _bodyParts => _isEnglish ? 'Body parts' : 'Элементы кузова';

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);
    final bool isDark = theme.brightness == Brightness.dark;
    final ReportPartTemplate selectedPart = session.template.parts.firstWhere(
      (ReportPartTemplate item) => item.id == (session.selectedPartId ?? session.template.parts.first.id),
      orElse: () => session.template.parts.first,
    );
    final ReportPointTemplate? selectedPoint = selectedPart.points.cast<ReportPointTemplate?>().firstWhere(
      (ReportPointTemplate? item) => item?.id == session.selectedPointId,
      orElse: () => selectedPart.points.isEmpty ? null : selectedPart.points.first,
    );

    return SafeArea(
      bottom: false,
      child: ColoredBox(
        color: theme.colorScheme.surface,
        child: Column(
          children: <Widget>[
            Padding(
              padding: const EdgeInsets.fromLTRB(12, 12, 12, 8),
              child: Row(
                children: <Widget>[
                  IconButton(
                    onPressed: onBackPressed,
                    icon: const Icon(Icons.arrow_back_ios_new),
                  ),
                  Expanded(
                    child: Text(
                      _title,
                      textAlign: TextAlign.center,
                      style: TextStyle(
                        color: theme.colorScheme.onSurface,
                        fontSize: 18,
                        fontWeight: FontWeight.w800,
                      ),
                    ),
                  ),
                  const SizedBox(width: 48),
                ],
              ),
            ),
            Expanded(
              child: ListView(
                padding: const EdgeInsets.fromLTRB(12, 0, 12, 24),
                children: <Widget>[
                  _SummaryCard(
                    isDark: isDark,
                    vehicleLabel: _vehicle,
                    companyLabel: _company,
                    expertLabel: _expert,
                    recordedLabel: _recorded,
                    session: session,
                  ),
                  const SizedBox(height: 12),
                  _LiveMeasurementCard(
                    isDark: isDark,
                    isConnected: isConnected,
                    hasLiveMeasurement: hasLiveMeasurement,
                    liveValueLabel: liveValueLabel,
                    liveStatusMessage: liveStatusMessage,
                    noMeasurementLabel: _noMeasurement,
                    notConnectedLabel: _notConnected,
                  ),
                  const SizedBox(height: 12),
                  _SectionTitle(title: _schemaTitle),
                  const SizedBox(height: 8),
                  _BodySchemeCard(
                    isDark: isDark,
                    session: session,
                    onPartSelected: onPartSelected,
                  ),
                  const SizedBox(height: 12),
                  _SectionTitle(title: _bodyParts),
                  const SizedBox(height: 8),
                  Wrap(
                    spacing: 8,
                    runSpacing: 8,
                    children: session.template.parts.map((ReportPartTemplate part) {
                      final bool selected = part.id == selectedPart.id;
                      final int count = session.measurements
                          .where((ReportMeasurementRecord item) => item.partId == part.id)
                          .length;
                      return ChoiceChip(
                        label: Text('${part.label} ($count/${part.points.length})'),
                        selected: selected,
                        onSelected: (_) => onPartSelected(part.id),
                      );
                    }).toList(growable: false),
                  ),
                  const SizedBox(height: 12),
                  _SectionTitle(title: _pointsTitle),
                  const SizedBox(height: 8),
                  _PartPointsCard(
                    isDark: isDark,
                    choosePointLabel: _choosePoint,
                    selectedPart: selectedPart,
                    selectedPointId: selectedPoint?.id,
                    measurements: session.measurements,
                    onPointSelected: onPointSelected,
                  ),
                  const SizedBox(height: 16),
                  SizedBox(
                    height: 52,
                    child: FilledButton(
                      onPressed: selectedPoint == null ? null : onCapturePressed,
                      child: Text(_savePoint),
                    ),
                  ),
                  const SizedBox(height: 10),
                  SizedBox(
                    height: 52,
                    child: OutlinedButton(
                      onPressed: onFinishPressed,
                      child: Text(_finish),
                    ),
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

class _SectionTitle extends StatelessWidget {
  const _SectionTitle({required this.title});

  final String title;

  @override
  Widget build(BuildContext context) {
    return Text(
      title,
      style: const TextStyle(
        fontSize: 16,
        fontWeight: FontWeight.w800,
      ),
    );
  }
}

class _SummaryCard extends StatelessWidget {
  const _SummaryCard({
    required this.isDark,
    required this.vehicleLabel,
    required this.companyLabel,
    required this.expertLabel,
    required this.recordedLabel,
    required this.session,
  });

  final bool isDark;
  final String vehicleLabel;
  final String companyLabel;
  final String expertLabel;
  final String recordedLabel;
  final ActiveReportSession session;

  @override
  Widget build(BuildContext context) {
    final Color borderColor =
        isDark ? const Color(0xFF2D3640) : const Color(0xFFE1E6EF);
    final Color cardColor = isDark ? const Color(0xFF1B2027) : Colors.white;
    final Color secondary =
        isDark ? const Color(0xFF96A0AD) : const Color(0xFF6B7280);
    return Container(
      padding: const EdgeInsets.all(14),
      decoration: BoxDecoration(
        color: cardColor,
        borderRadius: BorderRadius.circular(16),
        border: Border.all(color: borderColor),
      ),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: <Widget>[
          Text(
            '$vehicleLabel: ${session.draft.brand} ${session.draft.model}',
            style: const TextStyle(fontSize: 16, fontWeight: FontWeight.w800),
          ),
          const SizedBox(height: 6),
          Text(
            '${session.draft.carBody?.name} • $companyLabel: ${session.draft.company} • $expertLabel: ${session.draft.expert}',
            style: TextStyle(color: secondary, fontWeight: FontWeight.w600),
          ),
          const SizedBox(height: 6),
          Text(
            '$recordedLabel: ${session.measurements.length}',
            style: TextStyle(color: secondary, fontWeight: FontWeight.w700),
          ),
        ],
      ),
    );
  }
}

class _LiveMeasurementCard extends StatelessWidget {
  const _LiveMeasurementCard({
    required this.isDark,
    required this.isConnected,
    required this.hasLiveMeasurement,
    required this.liveValueLabel,
    required this.liveStatusMessage,
    required this.noMeasurementLabel,
    required this.notConnectedLabel,
  });

  final bool isDark;
  final bool isConnected;
  final bool hasLiveMeasurement;
  final String liveValueLabel;
  final String liveStatusMessage;
  final String noMeasurementLabel;
  final String notConnectedLabel;

  @override
  Widget build(BuildContext context) {
    final Color borderColor =
        isDark ? const Color(0xFF2D3640) : const Color(0xFFE1E6EF);
    final Color cardColor = isDark ? const Color(0xFF1B2027) : Colors.white;
    final String helper = !isConnected
        ? notConnectedLabel
        : (!hasLiveMeasurement ? noMeasurementLabel : liveStatusMessage);

    return Container(
      padding: const EdgeInsets.all(14),
      decoration: BoxDecoration(
        color: cardColor,
        borderRadius: BorderRadius.circular(16),
        border: Border.all(color: borderColor),
      ),
      child: Row(
        children: <Widget>[
          Container(
            width: 56,
            height: 56,
            decoration: BoxDecoration(
              color: isConnected
                  ? const Color(0xFFE8FBEF)
                  : const Color(0xFFF3F4F6),
              borderRadius: BorderRadius.circular(16),
            ),
            child: Icon(
              isConnected ? Icons.bluetooth_connected : Icons.bluetooth_disabled,
              color: isConnected ? const Color(0xFF15803D) : const Color(0xFF6B7280),
            ),
          ),
          const SizedBox(width: 12),
          Expanded(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: <Widget>[
                Text(
                  hasLiveMeasurement ? liveValueLabel : '--',
                  style: const TextStyle(fontSize: 22, fontWeight: FontWeight.w800),
                ),
                const SizedBox(height: 4),
                Text(
                  helper,
                  style: const TextStyle(fontSize: 13, fontWeight: FontWeight.w600),
                ),
              ],
            ),
          ),
        ],
      ),
    );
  }
}

class _BodySchemeCard extends StatelessWidget {
  const _BodySchemeCard({
    required this.isDark,
    required this.session,
    required this.onPartSelected,
  });

  final bool isDark;
  final ActiveReportSession session;
  final ValueChanged<String> onPartSelected;

  @override
  Widget build(BuildContext context) {
    final Color borderColor =
        isDark ? const Color(0xFF2D3640) : const Color(0xFFE1E6EF);
    final Color cardColor = isDark ? const Color(0xFF1B2027) : Colors.white;
    final ReportBodyBounds bounds = session.template.bounds;
    final double xRange = math.max(1, bounds.maxX - bounds.minX);
    final double yRange = math.max(1, bounds.maxY - bounds.minY);

    return Container(
      height: 320,
      padding: const EdgeInsets.all(12),
      decoration: BoxDecoration(
        color: cardColor,
        borderRadius: BorderRadius.circular(16),
        border: Border.all(color: borderColor),
      ),
      child: LayoutBuilder(
        builder: (BuildContext context, BoxConstraints constraints) {
          return Stack(
            children: session.template.parts.map((ReportPartTemplate part) {
              final bool selected = part.id == session.selectedPartId;
              final double left =
                  ((part.x - bounds.minX) / xRange) * (constraints.maxWidth - 96);
              final double top =
                  ((bounds.maxY - part.y) / yRange) * (constraints.maxHeight - 42);
              final double width = (52 * part.z).clamp(56, 110).toDouble();
              return Positioned(
                left: left.clamp(0, math.max(0, constraints.maxWidth - width)),
                top: top.clamp(0, math.max(0, constraints.maxHeight - 36)),
                child: Transform.rotate(
                  angle: part.angle * math.pi / 180,
                  child: GestureDetector(
                    onTap: () => onPartSelected(part.id),
                    child: Container(
                      width: width,
                      padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 6),
                      decoration: BoxDecoration(
                        color: selected
                            ? const Color(0xFF111111)
                            : (isDark
                                  ? const Color(0xFF26303A)
                                  : const Color(0xFFF3F4F6)),
                        borderRadius: BorderRadius.circular(12),
                        border: Border.all(
                          color: selected
                              ? const Color(0xFF111111)
                              : (isDark
                                    ? const Color(0xFF3A4652)
                                    : const Color(0xFFD1D5DB)),
                        ),
                      ),
                      child: Text(
                        part.label,
                        maxLines: 2,
                        overflow: TextOverflow.ellipsis,
                        textAlign: TextAlign.center,
                        style: TextStyle(
                          color: selected ? Colors.white : null,
                          fontSize: 11,
                          fontWeight: FontWeight.w700,
                        ),
                      ),
                    ),
                  ),
                ),
              );
            }).toList(growable: false),
          );
        },
      ),
    );
  }
}

class _PartPointsCard extends StatelessWidget {
  const _PartPointsCard({
    required this.isDark,
    required this.choosePointLabel,
    required this.selectedPart,
    required this.selectedPointId,
    required this.measurements,
    required this.onPointSelected,
  });

  final bool isDark;
  final String choosePointLabel;
  final ReportPartTemplate selectedPart;
  final String? selectedPointId;
  final List<ReportMeasurementRecord> measurements;
  final ValueChanged<String> onPointSelected;

  @override
  Widget build(BuildContext context) {
    final Color borderColor =
        isDark ? const Color(0xFF2D3640) : const Color(0xFFE1E6EF);
    final Color cardColor = isDark ? const Color(0xFF1B2027) : Colors.white;
    final List<ReportPointTemplate> points = selectedPart.points;
    final List<double> xs = points.map((ReportPointTemplate item) => item.x).toList();
    final List<double> ys = points.map((ReportPointTemplate item) => item.y).toList();
    final double minX = xs.isEmpty ? 0 : xs.reduce(math.min);
    final double maxX = xs.isEmpty ? 1 : xs.reduce(math.max);
    final double minY = ys.isEmpty ? 0 : ys.reduce(math.min);
    final double maxY = ys.isEmpty ? 1 : ys.reduce(math.max);
    final double xRange = math.max(1, maxX - minX);
    final double yRange = math.max(1, maxY - minY);

    return Container(
      padding: const EdgeInsets.all(14),
      decoration: BoxDecoration(
        color: cardColor,
        borderRadius: BorderRadius.circular(16),
        border: Border.all(color: borderColor),
      ),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: <Widget>[
          Text(
            selectedPart.label,
            style: const TextStyle(fontSize: 16, fontWeight: FontWeight.w800),
          ),
          const SizedBox(height: 4),
          Text(
            choosePointLabel,
            style: const TextStyle(fontSize: 13, fontWeight: FontWeight.w600),
          ),
          const SizedBox(height: 12),
          SizedBox(
            height: 240,
            child: LayoutBuilder(
              builder: (BuildContext context, BoxConstraints constraints) {
                return Stack(
                  children: points.map((ReportPointTemplate point) {
                    final ReportMeasurementRecord? record =
                        measurements.cast<ReportMeasurementRecord?>().firstWhere(
                              (ReportMeasurementRecord? item) =>
                                  item?.pointId == point.id,
                              orElse: () => null,
                            );
                    final bool selected = point.id == selectedPointId;
                    final double left =
                        ((point.x - minX) / xRange) * (constraints.maxWidth - 34);
                    final double top =
                        ((point.y - minY) / yRange) * (constraints.maxHeight - 34);
                    return Positioned(
                      left: left,
                      top: top,
                      child: GestureDetector(
                        onTap: () => onPointSelected(point.id),
                        child: Container(
                          width: 34,
                          height: 34,
                          decoration: BoxDecoration(
                            color: record == null
                                ? (selected
                                      ? const Color(0xFF111111)
                                      : const Color(0xFFE5E7EB))
                                : _colorFromHex(record.colorHex),
                            shape: BoxShape.circle,
                            border: Border.all(
                              color: selected ? const Color(0xFF111111) : Colors.white,
                              width: 2,
                            ),
                          ),
                          alignment: Alignment.center,
                          child: Text(
                            '${point.number}',
                            style: TextStyle(
                              color: record == null && !selected
                                  ? const Color(0xFF111111)
                                  : Colors.white,
                              fontSize: 12,
                              fontWeight: FontWeight.w800,
                            ),
                          ),
                        ),
                      ),
                    );
                  }).toList(growable: false),
                );
              },
            ),
          ),
        ],
      ),
    );
  }

  Color _colorFromHex(String hex) {
    final String normalized = hex.replaceFirst('#', '');
    final String value = normalized.length == 6 ? 'FF$normalized' : normalized;
    return Color(int.parse(value, radix: 16));
  }
}
