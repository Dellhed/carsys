import 'package:flutter/material.dart';

import '../app_settings.dart';
import '../models/app_models.dart';

class ReportDetailScreen extends StatelessWidget {
  const ReportDetailScreen({
    super.key,
    required this.language,
    required this.report,
    required this.onBackPressed,
  });

  final AppLanguage language;
  final ArchivedReport report;
  final VoidCallback onBackPressed;

  bool get _isEnglish => language == AppLanguage.english;

  String get _title => _isEnglish ? 'Report card' : '\u041a\u0430\u0440\u0442\u043e\u0447\u043a\u0430 \u043e\u0442\u0447\u0435\u0442\u0430';
  String get _vehicle => _isEnglish ? 'Vehicle' : '\u0410\u0432\u0442\u043e\u043c\u043e\u0431\u0438\u043b\u044c';
  String get _company => _isEnglish ? 'Company' : '\u041a\u043e\u043c\u043f\u0430\u043d\u0438\u044f';
  String get _expert => _isEnglish ? 'Expert' : '\u042d\u043a\u0441\u043f\u0435\u0440\u0442';
  String get _device => _isEnglish ? 'Device' : '\u0423\u0441\u0442\u0440\u043e\u0439\u0441\u0442\u0432\u043e';
  String get _owner => _isEnglish ? 'Owner' : '\u0412\u043b\u0430\u0434\u0435\u043b\u0435\u0446';
  String get _phone => _isEnglish ? 'Phone' : '\u0422\u0435\u043b\u0435\u0444\u043e\u043d';
  String get _plate => _isEnglish ? 'Plate' : '\u0413\u043e\u0441. \u043d\u043e\u043c\u0435\u0440';
  String get _vin => 'VIN';
  String get _year => _isEnglish ? 'Year' : '\u0413\u043e\u0434';
  String get _color => _isEnglish ? 'Color' : '\u0426\u0432\u0435\u0442';
  String get _mileage => _isEnglish ? 'Mileage' : '\u041f\u0440\u043e\u0431\u0435\u0433';
  String get _comment => _isEnglish ? 'Comment' : '\u041a\u043e\u043c\u043c\u0435\u043d\u0442\u0430\u0440\u0438\u0439';
  String get _measurements => _isEnglish ? 'Measurements by part' : '\u0417\u0430\u043c\u0435\u0440\u044b \u043f\u043e \u044d\u043b\u0435\u043c\u0435\u043d\u0442\u0430\u043c';

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);
    final bool isDark = theme.brightness == Brightness.dark;
    final Map<String, List<ReportMeasurementRecord>> grouped =
        <String, List<ReportMeasurementRecord>>{};

    for (final ReportMeasurementRecord item in report.measurements) {
      grouped.putIfAbsent(item.partLabel, () => <ReportMeasurementRecord>[]).add(item);
    }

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
                  _InfoCard(
                    isDark: isDark,
                    title: report.title,
                    lines: <String>[
                      '$_vehicle: ${report.brand} ${report.model} • ${report.carBody}',
                      '$_company: ${report.company}',
                      '$_expert: ${report.expert}',
                      '$_device: ${report.metadata.deviceName ?? '--'} / ${report.metadata.deviceSerial ?? '--'}',
                    ],
                  ),
                  const SizedBox(height: 12),
                  _InfoCard(
                    isDark: isDark,
                    title: _owner,
                    lines: <String>[
                      '$_owner: ${report.metadata.ownerName ?? '--'}',
                      '$_phone: ${report.metadata.ownerPhone ?? '--'}',
                      '$_plate: ${report.metadata.plate ?? '--'}',
                      '$_vin: ${report.metadata.vin ?? '--'}',
                      '$_year: ${report.metadata.year ?? '--'}',
                      '$_color: ${report.metadata.color ?? '--'}',
                      '$_mileage: ${report.metadata.mileage ?? '--'}',
                    ],
                  ),
                  const SizedBox(height: 12),
                  _InfoCard(
                    isDark: isDark,
                    title: _comment,
                    lines: <String>[report.metadata.comment ?? '--'],
                  ),
                  const SizedBox(height: 12),
                  Text(
                    _measurements,
                    style: const TextStyle(fontSize: 16, fontWeight: FontWeight.w800),
                  ),
                  const SizedBox(height: 8),
                  ...grouped.entries.map((MapEntry<String, List<ReportMeasurementRecord>> entry) {
                    return Padding(
                      padding: const EdgeInsets.only(bottom: 10),
                      child: _MeasurementsByPartCard(
                        isDark: isDark,
                        partName: entry.key,
                        records: entry.value,
                      ),
                    );
                  }),
                ],
              ),
            ),
          ],
        ),
      ),
    );
  }
}

class _InfoCard extends StatelessWidget {
  const _InfoCard({
    required this.isDark,
    required this.title,
    required this.lines,
  });

  final bool isDark;
  final String title;
  final List<String> lines;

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
            title,
            style: const TextStyle(fontSize: 16, fontWeight: FontWeight.w800),
          ),
          const SizedBox(height: 8),
          ...lines.map(
            (String line) => Padding(
              padding: const EdgeInsets.only(bottom: 4),
              child: Text(
                line,
                style: TextStyle(
                  color: secondary,
                  fontWeight: FontWeight.w600,
                ),
              ),
            ),
          ),
        ],
      ),
    );
  }
}

class _MeasurementsByPartCard extends StatelessWidget {
  const _MeasurementsByPartCard({
    required this.isDark,
    required this.partName,
    required this.records,
  });

  final bool isDark;
  final String partName;
  final List<ReportMeasurementRecord> records;

  @override
  Widget build(BuildContext context) {
    final Color borderColor =
        isDark ? const Color(0xFF2D3640) : const Color(0xFFE1E6EF);
    final Color cardColor = isDark ? const Color(0xFF1B2027) : Colors.white;
    final Color secondary =
        isDark ? const Color(0xFF96A0AD) : const Color(0xFF6B7280);
    final List<ReportMeasurementRecord> sorted =
        List<ReportMeasurementRecord>.from(records)
          ..sort((ReportMeasurementRecord a, ReportMeasurementRecord b) {
            return a.pointNumber.compareTo(b.pointNumber);
          });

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
            partName,
            style: const TextStyle(fontSize: 15, fontWeight: FontWeight.w800),
          ),
          const SizedBox(height: 10),
          ...sorted.map((ReportMeasurementRecord item) {
            return Padding(
              padding: const EdgeInsets.only(bottom: 8),
              child: Row(
                children: <Widget>[
                  Container(
                    width: 30,
                    height: 30,
                    alignment: Alignment.center,
                    decoration: BoxDecoration(
                      color: _colorFromHex(item.colorHex),
                      shape: BoxShape.circle,
                    ),
                    child: Text(
                      '${item.pointNumber}',
                      style: const TextStyle(
                        color: Colors.white,
                        fontSize: 12,
                        fontWeight: FontWeight.w800,
                      ),
                    ),
                  ),
                  const SizedBox(width: 10),
                  Expanded(
                    child: Column(
                      crossAxisAlignment: CrossAxisAlignment.start,
                      children: <Widget>[
                        Text(
                          '${item.valueMicrons} мкм • ${item.metalType}',
                          style: const TextStyle(fontWeight: FontWeight.w700),
                        ),
                        Text(
                          item.statusMessage,
                          style: TextStyle(
                            color: secondary,
                            fontWeight: FontWeight.w600,
                          ),
                        ),
                      ],
                    ),
                  ),
                ],
              ),
            );
          }),
        ],
      ),
    );
  }
}

Color _colorFromHex(String colorHex) {
  final String normalized = colorHex.replaceAll('#', '');
  final String value = normalized.length == 6 ? 'FF$normalized' : normalized;
  return Color(int.parse(value, radix: 16));
}
