import 'package:flutter/material.dart';

import '../app_settings.dart';
import '../models/app_models.dart';

class ArchiveScreen extends StatelessWidget {
  const ArchiveScreen({
    super.key,
    required this.language,
    required this.reports,
    this.onReportTap,
  });

  final AppLanguage language;
  final List<ArchivedReport> reports;
  final ValueChanged<ArchivedReport>? onReportTap;

  @override
  Widget build(BuildContext context) {
    final AppStrings strings = AppStrings.of(language);
    final ThemeData theme = Theme.of(context);
    final bool isDark = theme.brightness == Brightness.dark;

    return SafeArea(
      bottom: false,
      child: ColoredBox(
        color: theme.colorScheme.surface,
        child: Column(
          children: <Widget>[
            const SizedBox(height: 14),
            Text(
              strings.archiveTitle,
              style: TextStyle(
                color: theme.colorScheme.onSurface,
                fontSize: 18,
                fontWeight: FontWeight.w800,
                letterSpacing: 0.5,
              ),
            ),
            const SizedBox(height: 18),
            Expanded(
              child: reports.isEmpty
                  ? _EmptyArchive(language: language, isDark: isDark)
                  : ListView.separated(
                      padding: const EdgeInsets.symmetric(horizontal: 12),
                      itemCount: reports.length,
                      separatorBuilder: (_, _) => const SizedBox(height: 10),
                      itemBuilder: (BuildContext context, int index) {
                        return _ArchiveReportCard(
                          report: reports[index],
                          language: language,
                          isDark: isDark,
                          onTap: onReportTap == null
                              ? null
                              : () => onReportTap!(reports[index]),
                        );
                      },
                    ),
            ),
          ],
        ),
      ),
    );
  }
}

class _EmptyArchive extends StatelessWidget {
  const _EmptyArchive({
    required this.language,
    required this.isDark,
  });

  final AppLanguage language;
  final bool isDark;

  @override
  Widget build(BuildContext context) {
    final AppStrings strings = AppStrings.of(language);
    return Padding(
      padding: const EdgeInsets.symmetric(horizontal: 28),
      child: Column(
        mainAxisAlignment: MainAxisAlignment.center,
        children: <Widget>[
          Icon(
            Icons.inventory_2_outlined,
            size: 42,
            color: isDark ? const Color(0xFF96A0AD) : const Color(0xFF94A3B8),
          ),
          const SizedBox(height: 14),
          Text(
            strings.archiveEmpty,
            textAlign: TextAlign.center,
            style: TextStyle(
              color: isDark ? const Color(0xFFF5F7FA) : const Color(0xFF111111),
              fontSize: 18,
              fontWeight: FontWeight.w800,
            ),
          ),
          const SizedBox(height: 8),
          Text(
            strings.archiveEmptyHint,
            textAlign: TextAlign.center,
            style: TextStyle(
              color: isDark ? const Color(0xFF96A0AD) : const Color(0xFF6B7280),
              fontSize: 14,
              fontWeight: FontWeight.w600,
            ),
          ),
        ],
      ),
    );
  }
}

class _ArchiveReportCard extends StatelessWidget {
  const _ArchiveReportCard({
    required this.report,
    required this.language,
    required this.isDark,
    this.onTap,
  });

  final ArchivedReport report;
  final AppLanguage language;
  final bool isDark;
  final VoidCallback? onTap;

  String _dateLabel() {
    String twoDigits(int value) => value.toString().padLeft(2, '0');
    final DateTime date = report.createdAt;
    return '${twoDigits(date.day)}.${twoDigits(date.month)}.${date.year} ${twoDigits(date.hour)}:${twoDigits(date.minute)}';
  }

  @override
  Widget build(BuildContext context) {
    final AppStrings strings = AppStrings.of(language);
    final Color borderColor =
        isDark ? const Color(0xFF2D3640) : const Color(0xFFE1E6EF);
    final Color cardColor =
        isDark ? const Color(0xFF1B2027) : Colors.white;
    final Color secondaryText =
        isDark ? const Color(0xFF96A0AD) : const Color(0xFF6B7280);
    final Color mainText =
        isDark ? const Color(0xFFF5F7FA) : const Color(0xFF322A2A);

    return Material(
      color: Colors.transparent,
      child: InkWell(
        onTap: onTap,
        borderRadius: BorderRadius.circular(16),
        child: Container(
          padding: const EdgeInsets.fromLTRB(12, 12, 12, 12),
          decoration: BoxDecoration(
            color: cardColor,
            borderRadius: BorderRadius.circular(16),
            border: Border.all(color: borderColor),
          ),
          child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: <Widget>[
          Row(
            children: <Widget>[
              Text(
                '#${report.id}',
                style: TextStyle(
                  color: secondaryText,
                  fontWeight: FontWeight.w700,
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
                _dateLabel(),
                style: TextStyle(
                  color: secondaryText,
                  fontWeight: FontWeight.w600,
                ),
              ),
            ],
          ),
          const SizedBox(height: 10),
          Text(
            report.title,
            style: TextStyle(
              color: mainText,
              fontSize: 18,
              fontWeight: FontWeight.w800,
            ),
          ),
          const SizedBox(height: 4),
          Text(
            '${report.brand}  •  ${report.model}',
            style: TextStyle(
              color: secondaryText,
              fontSize: 13,
              fontWeight: FontWeight.w700,
            ),
          ),
          const SizedBox(height: 12),
          Row(
            children: <Widget>[
              Container(
                width: 42,
                height: 42,
                decoration: BoxDecoration(
                  color: isDark ? const Color(0xFF151A20) : const Color(0xFFF8FAFC),
                  borderRadius: BorderRadius.circular(12),
                ),
                child: Icon(
                  Icons.directions_car_outlined,
                  color: mainText,
                ),
              ),
              const SizedBox(width: 12),
              Expanded(
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: <Widget>[
                    Text(
                      report.carBody,
                      style: TextStyle(
                        color: mainText,
                        fontSize: 15,
                        fontWeight: FontWeight.w700,
                      ),
                    ),
                    const SizedBox(height: 2),
                    Text(
                      '${strings.archiveMeasurements}: ${report.measurementCount}',
                      style: TextStyle(
                        color: secondaryText,
                        fontSize: 13,
                        fontWeight: FontWeight.w600,
                      ),
                    ),
                  ],
                ),
              ),
              Text(
                report.lastValueMm.toStringAsFixed(3),
                style: TextStyle(
                  color: mainText,
                  fontSize: 22,
                  fontWeight: FontWeight.w800,
                ),
              ),
            ],
          ),
          const SizedBox(height: 12),
          Container(
            width: double.infinity,
            padding: const EdgeInsets.symmetric(horizontal: 10, vertical: 8),
            decoration: BoxDecoration(
              color: isDark ? const Color(0xFF151A20) : const Color(0xFFF8FAFC),
              borderRadius: BorderRadius.circular(12),
            ),
            child: Text(
              report.statusMessage,
              style: TextStyle(
                color: mainText,
                fontSize: 13,
                fontWeight: FontWeight.w700,
              ),
            ),
          ),
        ],
      ),
        ),
      ),
    );
  }
}
