import 'dart:typed_data';

import 'package:pdf/pdf.dart';
import 'package:pdf/widgets.dart' as pw;
import 'package:printing/printing.dart';
import 'package:share_plus/share_plus.dart';

import '../app_settings.dart';
import '../models/app_models.dart';

/// Generates and exports reports as PDF or TXT, matching the DPM555 format.
class ReportExportService {
  // ─── Public API ──────────────────────────────────────────────────────────

  static Future<void> exportPdf(
    ArchivedReport report,
    AppLanguage language,
  ) async {
    final AppStrings s = AppStrings.of(language);

    // Fonts with Cyrillic support (cached after first download).
    final pw.Font font = await PdfGoogleFonts.notoSansRegular();
    final pw.Font fontBold = await PdfGoogleFonts.notoSansBold();

    final pw.Document doc = pw.Document(
      theme: pw.ThemeData.withFont(base: font, bold: fontBold),
    );

    final Map<String, List<ReportMeasurementRecord>> grouped =
        _groupByPart(report.measurements);

    doc.addPage(
      pw.MultiPage(
        pageFormat: PdfPageFormat.a4,
        margin: const pw.EdgeInsets.symmetric(horizontal: 40, vertical: 40),
        footer: (pw.Context ctx) => _buildFooter(ctx, s),
        build: (pw.Context ctx) {
          return <pw.Widget>[
            // ── Title ──────────────────────────────────────────────────────
            pw.Center(
              child: pw.Text(
                s.pdfReport,
                style: pw.TextStyle(
                  fontSize: 22,
                  fontWeight: pw.FontWeight.bold,
                ),
              ),
            ),
            pw.SizedBox(height: 6),
            pw.Divider(thickness: 1),
            pw.SizedBox(height: 10),

            // ── Company ────────────────────────────────────────────────────
            _labelValue(s.pdfCompany, report.company, bold: true),
            pw.SizedBox(height: 12),

            // ── Car data ───────────────────────────────────────────────────
            _sectionHeader('${s.pdfCarData}:'),
            pw.SizedBox(height: 6),
            _labelValue(s.pdfBrand, report.brand),
            _labelValue(s.pdfModel, report.model),
            _labelValue(s.pdfBodyType, report.carBody),
            _labelValue(s.pdfColor, report.metadata.color ?? '--'),
            _labelValue(s.pdfYear, report.metadata.year ?? '--'),
            _labelValue(s.pdfMileage, report.metadata.mileage ?? '--'),
            _labelValue(s.pdfPlate, report.metadata.plate ?? '--'),
            _labelValue('VIN', report.metadata.vin ?? '--'),
            pw.SizedBox(height: 12),

            // ── Owner information ──────────────────────────────────────────
            _sectionHeader('${s.pdfOwnerInfo}:'),
            pw.SizedBox(height: 6),
            _labelValue(s.pdfPhone, report.metadata.ownerPhone ?? '--'),
            _labelValue(s.pdfOwnerName, report.metadata.ownerName ?? '--'),
            pw.SizedBox(height: 12),

            // ── Detailed measurements ──────────────────────────────────────
            _sectionHeader(s.pdfDetailedMeasurements),
            pw.SizedBox(height: 8),

            ...grouped.entries.expand(
              (MapEntry<String, List<ReportMeasurementRecord>> entry) {
                if (entry.value.isEmpty) {
                  return <pw.Widget>[];
                }
                final List<ReportMeasurementRecord> sorted =
                    List<ReportMeasurementRecord>.from(entry.value)
                      ..sort(
                        (ReportMeasurementRecord a,
                                ReportMeasurementRecord b) =>
                            a.pointNumber.compareTo(b.pointNumber),
                      );
                return <pw.Widget>[
                  _partHeader(entry.key),
                  pw.SizedBox(height: 4),
                  _measurementTable(sorted, s),
                  pw.SizedBox(height: 16),
                ];
              },
            ),

            // ── Legend ─────────────────────────────────────────────────────
            pw.SizedBox(height: 4),
            _legendRow('FE', s.pdfFe, PdfColors.blue200),
            pw.SizedBox(height: 3),
            _legendRow('NFE', s.pdfNfe, PdfColors.orange200),
            pw.SizedBox(height: 3),
            _legendRow('ZN', s.pdfZn, PdfColors.green200),
            pw.SizedBox(height: 3),
            _legendRow('P', s.pdfPutty, PdfColors.red200),
            pw.SizedBox(height: 14),

            // ── Comment ────────────────────────────────────────────────────
            if ((report.metadata.comment ?? '').isNotEmpty) ...<pw.Widget>[
              _sectionHeader('${s.reportCommentField}:'),
              pw.SizedBox(height: 4),
              pw.Text(
                report.metadata.comment!,
                style: const pw.TextStyle(fontSize: 11),
              ),
              pw.SizedBox(height: 12),
            ],

            // ── Report meta ────────────────────────────────────────────────
            pw.Divider(thickness: 0.5),
            pw.SizedBox(height: 6),
            _labelValue(s.pdfReportCreated, _formatDate(report.createdAt)),
            _labelValue(s.pdfExpert, report.expert),
            _labelValue(
              s.pdfDeviceName,
              report.metadata.deviceName ?? '--',
            ),
            _labelValue(
              s.pdfSerialNumber,
              report.metadata.deviceSerial ?? '--',
            ),
          ];
        },
      ),
    );

    final Uint8List bytes = await doc.save();
    final String filename = '${_safeFilename(report.title)}.pdf';
    await Printing.sharePdf(bytes: bytes, filename: filename);
  }

  static Future<void> exportTxt(
    ArchivedReport report,
    AppLanguage language,
  ) async {
    final AppStrings s = AppStrings.of(language);
    final StringBuffer buf = StringBuffer();

    buf.writeln(s.pdfReport);
    buf.writeln('${s.pdfCompany}:\t${report.company}');
    buf.writeln();

    buf.writeln('${s.pdfCarData}:');
    buf.writeln('${s.pdfBrand}:\t${report.brand}');
    buf.writeln('${s.pdfModel}:\t${report.model}');
    buf.writeln('${s.pdfBodyType}:\t${report.carBody}');
    buf.writeln('${s.pdfColor}:\t${report.metadata.color ?? '--'}');
    buf.writeln('${s.pdfYear}:\t${report.metadata.year ?? '--'}');
    buf.writeln('${s.pdfMileage}:\t${report.metadata.mileage ?? '--'}');
    buf.writeln('${s.pdfPlate}:\t${report.metadata.plate ?? '--'}');
    buf.writeln('VIN:\t${report.metadata.vin ?? '--'}');
    buf.writeln();

    buf.writeln('${s.pdfOwnerInfo}:');
    buf.writeln('${s.pdfPhone}:\t${report.metadata.ownerPhone ?? '--'}');
    buf.writeln('${s.pdfOwnerName}:\t${report.metadata.ownerName ?? '--'}');
    buf.writeln();

    buf.writeln('${s.pdfDetailedMeasurements}:');

    final Map<String, List<ReportMeasurementRecord>> grouped =
        _groupByPart(report.measurements);

    for (final MapEntry<String, List<ReportMeasurementRecord>> entry
        in grouped.entries) {
      if (entry.value.isEmpty) {
        continue;
      }
      buf.writeln(entry.key);
      buf.writeln(
        '#\t${s.pdfThickness} (${s.pdfUnitMkm})\t${s.pdfMetalType}\t${s.pdfNotes}',
      );

      final List<ReportMeasurementRecord> sorted =
          List<ReportMeasurementRecord>.from(entry.value)
            ..sort(
              (ReportMeasurementRecord a, ReportMeasurementRecord b) =>
                  a.pointNumber.compareTo(b.pointNumber),
            );

      for (final ReportMeasurementRecord rec in sorted) {
        final String metalStr = _metalTypeLabel(rec.flags, language);
        buf.writeln(
          '${rec.pointNumber}\t${rec.valueMicrons}\t$metalStr\t${rec.note}',
        );
      }
      buf.writeln();
    }

    if ((report.metadata.comment ?? '').isNotEmpty) {
      buf.writeln('${s.reportCommentField}:');
      buf.writeln(report.metadata.comment);
      buf.writeln();
    }

    buf.writeln('${s.pdfReportCreated}: ${_formatDate(report.createdAt)}');
    buf.writeln('${s.pdfExpert}:\t${report.expert}');
    buf.writeln('${s.pdfDeviceName}:\t${report.metadata.deviceName ?? '--'}');
    buf.writeln(
      '${s.pdfSerialNumber}:\t${report.metadata.deviceSerial ?? '--'}',
    );

    final String filename = _safeFilename(report.title);
    await Share.share(buf.toString(), subject: filename);
  }

  // ─── Private helpers ──────────────────────────────────────────────────────

  static Map<String, List<ReportMeasurementRecord>> _groupByPart(
    List<ReportMeasurementRecord> measurements,
  ) {
    final Map<String, List<ReportMeasurementRecord>> map =
        <String, List<ReportMeasurementRecord>>{};
    for (final ReportMeasurementRecord item in measurements) {
      map
          .putIfAbsent(item.partLabel, () => <ReportMeasurementRecord>[])
          .add(item);
    }
    return map;
  }

  static pw.Widget _labelValue(
    String label,
    String value, {
    bool bold = false,
  }) {
    return pw.Padding(
      padding: const pw.EdgeInsets.only(bottom: 3),
      child: pw.Row(
        crossAxisAlignment: pw.CrossAxisAlignment.start,
        children: <pw.Widget>[
          pw.SizedBox(
            width: 130,
            child: pw.Text(
              '$label:',
              style: bold
                  ? pw.TextStyle(
                      fontWeight: pw.FontWeight.bold,
                      fontSize: 11,
                    )
                  : const pw.TextStyle(fontSize: 11),
            ),
          ),
          pw.Expanded(
            child: pw.Text(
              value,
              style: bold
                  ? pw.TextStyle(
                      fontWeight: pw.FontWeight.bold,
                      fontSize: 11,
                    )
                  : const pw.TextStyle(fontSize: 11),
            ),
          ),
        ],
      ),
    );
  }

  static pw.Widget _sectionHeader(String text) {
    return pw.Text(
      text,
      style: pw.TextStyle(fontSize: 13, fontWeight: pw.FontWeight.bold),
    );
  }

  static pw.Widget _partHeader(String name) {
    return pw.Container(
      width: double.infinity,
      padding: const pw.EdgeInsets.symmetric(vertical: 5, horizontal: 8),
      decoration: const pw.BoxDecoration(color: PdfColors.grey300),
      child: pw.Text(
        name,
        textAlign: pw.TextAlign.center,
        style: pw.TextStyle(fontSize: 12, fontWeight: pw.FontWeight.bold),
      ),
    );
  }

  static pw.Widget _measurementTable(
    List<ReportMeasurementRecord> records,
    AppStrings s,
  ) {
    final pw.TextStyle headerStyle = pw.TextStyle(
      fontSize: 10,
      fontWeight: pw.FontWeight.bold,
    );
    const pw.TextStyle cellStyle = pw.TextStyle(fontSize: 10);

    return pw.Table(
      border: pw.TableBorder.all(color: PdfColors.grey600, width: 0.5),
      columnWidths: const <int, pw.TableColumnWidth>{
        0: pw.FixedColumnWidth(30),
        1: pw.FixedColumnWidth(70),
        2: pw.FlexColumnWidth(2),
        3: pw.FlexColumnWidth(3),
      },
      children: <pw.TableRow>[
        pw.TableRow(
          decoration: const pw.BoxDecoration(color: PdfColors.grey200),
          children: <pw.Widget>[
            _cell('#', headerStyle),
            _cell('${s.pdfThickness}\n(${s.pdfUnitMkm})', headerStyle),
            _cell(s.pdfMetalType, headerStyle),
            _cell(s.pdfNotes, headerStyle),
          ],
        ),
        ...records.map((ReportMeasurementRecord rec) {
          final String metalStr = _metalTypeLabel(rec.flags, s.language);
          return pw.TableRow(
            children: <pw.Widget>[
              _cellWithDot(rec.pointNumber.toString(), rec.colorHex, cellStyle),
              _cell(rec.valueMicrons.toString(), cellStyle),
              _cell(metalStr, cellStyle),
              _cell(rec.note, cellStyle),
            ],
          );
        }),
      ],
    );
  }

  static pw.Widget _cell(String text, pw.TextStyle style) {
    return pw.Padding(
      padding: const pw.EdgeInsets.symmetric(horizontal: 4, vertical: 4),
      child: pw.Text(text, style: style),
    );
  }

  static pw.Widget _cellWithDot(
    String text,
    String colorHex,
    pw.TextStyle style,
  ) {
    return pw.Padding(
      padding: const pw.EdgeInsets.symmetric(horizontal: 4, vertical: 4),
      child: pw.Row(
        mainAxisSize: pw.MainAxisSize.min,
        children: <pw.Widget>[
          pw.Container(
            width: 10,
            height: 10,
            decoration: pw.BoxDecoration(
              color: _pdfColorFromHex(colorHex),
              shape: pw.BoxShape.circle,
            ),
          ),
          pw.SizedBox(width: 4),
          pw.Text(text, style: style),
        ],
      ),
    );
  }

  static pw.Widget _legendRow(
    String badge,
    String description,
    PdfColor color,
  ) {
    return pw.Row(
      children: <pw.Widget>[
        pw.Container(
          width: 28,
          padding: const pw.EdgeInsets.symmetric(horizontal: 4, vertical: 2),
          decoration: pw.BoxDecoration(
            color: color,
            borderRadius: pw.BorderRadius.circular(3),
          ),
          child: pw.Text(
            badge,
            textAlign: pw.TextAlign.center,
            style: pw.TextStyle(fontSize: 9, fontWeight: pw.FontWeight.bold),
          ),
        ),
        pw.SizedBox(width: 8),
        pw.Text(description, style: const pw.TextStyle(fontSize: 10)),
      ],
    );
  }

  static pw.Widget _buildFooter(pw.Context ctx, AppStrings s) {
    return pw.Align(
      alignment: pw.Alignment.centerRight,
      child: pw.Text(
        '${s.pdfPageNum} ${ctx.pageNumber}',
        style: const pw.TextStyle(fontSize: 9, color: PdfColors.grey600),
      ),
    );
  }

  static String _metalTypeLabel(int flags, AppLanguage language) {
    final bool isFe = (flags & 0x02) == 0x02;
    final bool isNfe = (flags & 0x01) == 0x01;
    final bool isZn = (flags & 0x08) == 0x08;
    final bool isPutty = (flags & 0x04) == 0x04;

    final StringBuffer buf = StringBuffer();
    if (isFe) {
      buf.write('FE');
    } else if (isNfe) {
      buf.write('NFE');
    }
    if (isPutty) {
      if (buf.isNotEmpty) buf.write(' + ');
      buf.write(language == AppLanguage.russian ? 'Шпатлевка' : 'Putty');
    } else if (isZn) {
      if (buf.isNotEmpty) buf.write(' + ');
      buf.write('ZN');
    }
    return buf.isEmpty ? '--' : buf.toString();
  }

  static PdfColor _pdfColorFromHex(String colorHex) {
    try {
      final String hex = colorHex.replaceAll('#', '');
      final String value = hex.length == 6 ? 'FF$hex' : hex;
      final int argb = int.parse(value, radix: 16);
      final double r = ((argb >> 16) & 0xFF) / 255.0;
      final double g = ((argb >> 8) & 0xFF) / 255.0;
      final double b = (argb & 0xFF) / 255.0;
      return PdfColor(r, g, b);
    } catch (_) {
      return PdfColors.grey;
    }
  }

  static String _formatDate(DateTime dt) {
    String two(int v) => v.toString().padLeft(2, '0');
    return '${two(dt.day)}.${two(dt.month)}.${dt.year} '
        '${two(dt.hour)}:${two(dt.minute)}';
  }

  static String _safeFilename(String title) {
    return title.replaceAll(RegExp(r'[\/\\:*?"<>|]'), '_');
  }
}
