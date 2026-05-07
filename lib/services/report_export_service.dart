import 'dart:io';

import 'package:flutter/services.dart';
import 'package:path_provider/path_provider.dart';
import 'package:pdf/pdf.dart';
import 'package:pdf/widgets.dart' as pw;
import 'package:share_plus/share_plus.dart';

import '../app_settings.dart';
import '../models/app_models.dart';

/// Generates and exports reports.
class ReportExportService {
  static Future<void> exportTxt(
    ArchivedReport report,
    AppLanguage language,
  ) async {
    final AppStrings s = AppStrings.of(language);
    final _ExportText labels = _ExportText(language);
    final StringBuffer buf = StringBuffer();

    buf.writeln(labels.report);
    buf.writeln('${labels.company}:\t${report.company}');
    buf.writeln();

    buf.writeln('${labels.carData}:');
    buf.writeln('${labels.brand}:\t${report.brand}');
    buf.writeln('${labels.model}:\t${report.model}');
    buf.writeln('${labels.bodyType}:\t${report.carBody}');
    buf.writeln('${labels.color}:\t${report.metadata.color ?? '--'}');
    buf.writeln('${labels.year}:\t${report.metadata.year ?? '--'}');
    buf.writeln('${labels.mileage}:\t${report.metadata.mileage ?? '--'}');
    buf.writeln('${labels.plate}:\t${report.metadata.plate ?? '--'}');
    buf.writeln('VIN:\t${report.metadata.vin ?? '--'}');
    buf.writeln();

    buf.writeln('${labels.ownerInfo}:');
    buf.writeln('${labels.phone}:\t${report.metadata.ownerPhone ?? '--'}');
    buf.writeln('${labels.ownerName}:\t${report.metadata.ownerName ?? '--'}');
    buf.writeln();

    buf.writeln('${labels.detailedMeasurements}:');

    final Map<String, List<ReportMeasurementRecord>> grouped = _groupByPart(
      report.measurements,
    );

    for (final MapEntry<String, List<ReportMeasurementRecord>> entry
        in grouped.entries) {
      if (entry.value.isEmpty) {
        continue;
      }
      buf.writeln(entry.key);
      buf.writeln(
        '#\t${labels.thickness} (${labels.unitMkm})\t${labels.metalType}\t${labels.notes}',
      );

      final List<ReportMeasurementRecord> sorted =
          List<ReportMeasurementRecord>.from(entry.value)..sort(
            (ReportMeasurementRecord a, ReportMeasurementRecord b) =>
                a.pointNumber.compareTo(b.pointNumber),
          );

      for (final ReportMeasurementRecord rec in sorted) {
        final String metalStr = _metalTypeLabel(rec.flags, language);
        buf.writeln(
          '${rec.pointNumber}\t${rec.valueMicrons}\t$metalStr\t${_reportNote(rec)}',
        );
      }
      buf.writeln();
    }

    if ((report.metadata.comment ?? '').isNotEmpty) {
      buf.writeln('${s.reportCommentField}:');
      buf.writeln(report.metadata.comment);
      buf.writeln();
    }

    buf.writeln('${labels.reportCreated}: ${_formatDate(report.createdAt)}');
    buf.writeln('${labels.expert}:\t${report.expert}');
    buf.writeln('${labels.deviceName}:\t${report.metadata.deviceName ?? '--'}');
    buf.writeln(
      '${labels.serialNumber}:\t${report.metadata.deviceSerial ?? '--'}',
    );

    final String filename = _safeFilename(report.title);
    await Share.share(buf.toString(), subject: filename);
  }

  static Future<void> exportPdf(
    ArchivedReport report,
    AppLanguage language,
  ) async {
    final _ExportText labels = _ExportText(language);
    final ByteData fontData = await rootBundle.load('assets/fonts/arial.ttf');
    final pw.Font font = pw.Font.ttf(fontData);
    final String overviewSvg = await rootBundle.loadString(
      'assets/report_schemes/${_bodyFile(report.template.bodyId)}.svg',
    );
    final pw.MemoryImage? companyLogo = await _loadPdfImage(
      report.companyLogoPath,
    );
    final pw.MemoryImage? expertPhoto = await _loadPdfImage(
      report.expertPhotoPath,
    );

    final Map<String, List<ReportMeasurementRecord>> grouped = _groupByPartId(
      report.measurements,
    );
    final pw.Document doc = pw.Document();

    doc.addPage(
      pw.MultiPage(
        pageFormat: PdfPageFormat.a4,
        margin: const pw.EdgeInsets.fromLTRB(34, 24, 34, 30),
        theme: pw.ThemeData.withFont(base: font, bold: font),
        footer: (pw.Context context) => pw.Center(
          child: pw.Text(
            '${labels.page} ${context.pageNumber}',
            style: const pw.TextStyle(fontSize: 9),
          ),
        ),
        build: (pw.Context context) => <pw.Widget>[
          _pdfHeader(
            report,
            labels,
            overviewSvg,
            companyLogo: companyLogo,
            expertPhoto: expertPhoto,
          ),
          pw.SizedBox(height: 12),
          pw.Text(
            '${labels.detailedMeasurements}:',
            style: pw.TextStyle(fontSize: 12, fontWeight: pw.FontWeight.bold),
          ),
          pw.SizedBox(height: 8),
          ...grouped.entries.expand((
            MapEntry<String, List<ReportMeasurementRecord>> entry,
          ) {
            final ReportPartTemplate? part = _findPart(
              report.template,
              entry.key,
            );
            final String partLabel = part?.label ?? entry.value.first.partLabel;
            return <pw.Widget>[
              _pdfPartSection(
                partLabel: partLabel,
                part: part,
                records: entry.value,
                labels: labels,
                overviewSvg: overviewSvg,
              ),
              pw.SizedBox(height: 16),
            ];
          }),
          _pdfLegend(labels),
          pw.SizedBox(height: 12),
          pw.Text(
            labels.notes,
            style: pw.TextStyle(fontSize: 11, fontWeight: pw.FontWeight.bold),
          ),
          pw.SizedBox(height: 6),
          pw.Text(
            (report.metadata.comment ?? '').trim().isEmpty
                ? '--'
                : report.metadata.comment!.trim(),
            style: const pw.TextStyle(fontSize: 10),
          ),
          pw.SizedBox(height: 20),
          _pdfSignature(report, labels, expertPhoto: expertPhoto),
        ],
      ),
    );

    final Uint8List bytes = await doc.save();
    final String filename = '${_safeFilename(report.title)}.pdf';
    final Directory dir = await getTemporaryDirectory();
    final File file = File('${dir.path}${Platform.pathSeparator}$filename');
    await file.writeAsBytes(bytes, flush: true);

    await Share.shareXFiles(<XFile>[
      XFile(file.path, name: filename, mimeType: 'application/pdf'),
    ], subject: filename);
  }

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

  static Map<String, List<ReportMeasurementRecord>> _groupByPartId(
    List<ReportMeasurementRecord> measurements,
  ) {
    final Map<String, List<ReportMeasurementRecord>> map =
        <String, List<ReportMeasurementRecord>>{};
    for (final ReportMeasurementRecord item in measurements) {
      map.putIfAbsent(item.partId, () => <ReportMeasurementRecord>[]).add(item);
    }
    return map;
  }

  static ReportPartTemplate? _findPart(
    ReportBodyTemplate template,
    String partId,
  ) {
    for (final ReportPartTemplate part in template.parts) {
      if (part.id == partId) {
        return part;
      }
    }
    return null;
  }

  static String _reportNote(ReportMeasurementRecord record) {
    if (record.note.isEmpty) {
      return record.statusMessage;
    }
    if (record.note == record.statusMessage) {
      return record.note;
    }
    return '${record.statusMessage}. ${record.note}';
  }

  static String _metalTypeLabel(int flags, AppLanguage language) {
    final bool isFe = (flags & 0x02) == 0x02;
    final bool isNfe = (flags & 0x01) == 0x01;
    final bool isZn = (flags & 0x08) == 0x08;
    final bool isPutty = (flags & 0x04) == 0x04;

    if (isPutty) {
      final String prefix = isFe ? 'FE + ' : (isNfe ? 'NFE + ' : '');
      return language == AppLanguage.russian
          ? '$prefix\u0428\u043f\u0430\u0442\u043b\u0435\u0432\u043a\u0430'
          : '${prefix}Putty';
    }

    final StringBuffer buf = StringBuffer();
    if (isFe) {
      buf.write('FE');
    } else if (isNfe) {
      buf.write('NFE');
    }
    if (isZn) {
      if (buf.isNotEmpty) buf.write(' + ');
      buf.write('ZN');
    }
    return buf.isEmpty ? '--' : buf.toString();
  }

  static String _formatDate(DateTime dt) {
    String two(int v) => v.toString().padLeft(2, '0');
    return '${two(dt.day)}.${two(dt.month)}.${dt.year} '
        '${two(dt.hour)}:${two(dt.minute)}';
  }

  static String _safeFilename(String title) {
    return title.replaceAll(RegExp(r'[\/\\:*?"<>|]'), '_');
  }

  static String _bodyFile(String bodyId) {
    return switch (bodyId) {
      'station_wagon' => 'station_wagon',
      'pickup_4_doors' => 'pickup_4_doors',
      'pickup_2_doors' => 'pickup_2_doors',
      _ => bodyId,
    };
  }

  static Future<pw.MemoryImage?> _loadPdfImage(String? path) async {
    final String? trimmed = path?.trim();
    if (trimmed == null || trimmed.isEmpty) {
      return null;
    }
    final File file = File(trimmed);
    if (!await file.exists()) {
      return null;
    }
    return pw.MemoryImage(await file.readAsBytes());
  }

  static pw.Widget _pdfHeader(
    ArchivedReport report,
    _ExportText labels,
    String overviewSvg, {
    pw.MemoryImage? companyLogo,
    pw.MemoryImage? expertPhoto,
  }) {
    final List<pw.Widget> carLines = <pw.Widget>[
      _pdfLine(labels.brand, report.brand),
      _pdfLine(labels.model, report.model),
      _pdfLine(labels.bodyType, report.carBody),
      _pdfLine(labels.color, report.metadata.color ?? ''),
      _pdfLine(labels.year, report.metadata.year ?? ''),
      _pdfLine(labels.mileage, report.metadata.mileage ?? '0'),
      _pdfLine(labels.plate, report.metadata.plate ?? ''),
      _pdfLine('VIN', report.metadata.vin ?? ''),
    ];

    return pw.Column(
      crossAxisAlignment: pw.CrossAxisAlignment.start,
      children: <pw.Widget>[
        pw.Row(
          crossAxisAlignment: pw.CrossAxisAlignment.start,
          children: <pw.Widget>[
            pw.Expanded(
              child: pw.Column(
                crossAxisAlignment: pw.CrossAxisAlignment.start,
                children: <pw.Widget>[
                  if (companyLogo == null)
                    pw.Text(
                      'CARSYS',
                      style: pw.TextStyle(
                        fontSize: 27,
                        fontWeight: pw.FontWeight.bold,
                      ),
                    )
                  else
                    pw.Image(companyLogo, width: 88, height: 42),
                  pw.SizedBox(height: 4),
                  pw.Text(
                    report.company.isEmpty ? 'Expert company' : report.company,
                    style: pw.TextStyle(
                      fontSize: 11,
                      fontWeight: pw.FontWeight.bold,
                    ),
                  ),
                  pw.SizedBox(height: 8),
                  pw.Text(
                    '${labels.carData}:',
                    style: pw.TextStyle(
                      fontSize: 10,
                      fontWeight: pw.FontWeight.bold,
                    ),
                  ),
                  ...carLines,
                  pw.SizedBox(height: 5),
                  pw.Text(
                    '${labels.ownerInfo}:',
                    style: pw.TextStyle(
                      fontSize: 10,
                      fontWeight: pw.FontWeight.bold,
                    ),
                  ),
                  _pdfLine(labels.phone, report.metadata.ownerPhone ?? ''),
                  _pdfLine(labels.ownerName, report.metadata.ownerName ?? ''),
                ],
              ),
            ),
            pw.SizedBox(width: 24),
            pw.Expanded(
              child: pw.Column(
                children: <pw.Widget>[
                  pw.Text(
                    labels.reportTitleCase,
                    style: const pw.TextStyle(fontSize: 17),
                  ),
                  pw.SizedBox(height: 26),
                  pw.Container(
                    height: 130,
                    alignment: pw.Alignment.center,
                    child: pw.SvgImage(
                      svg: overviewSvg,
                      fit: pw.BoxFit.contain,
                    ),
                  ),
                ],
              ),
            ),
          ],
        ),
      ],
    );
  }

  static pw.Widget _pdfPartSection({
    required String partLabel,
    required ReportPartTemplate? part,
    required List<ReportMeasurementRecord> records,
    required _ExportText labels,
    required String overviewSvg,
  }) {
    final List<ReportMeasurementRecord> sorted =
        List<ReportMeasurementRecord>.from(records)..sort(
          (ReportMeasurementRecord a, ReportMeasurementRecord b) =>
              a.pointNumber.compareTo(b.pointNumber),
        );

    return pw.Column(
      crossAxisAlignment: pw.CrossAxisAlignment.stretch,
      children: <pw.Widget>[
        pw.Container(
          height: 24,
          alignment: pw.Alignment.center,
          color: const PdfColor.fromInt(0xFFF0F0F0),
          child: pw.Text(
            partLabel,
            style: pw.TextStyle(fontSize: 10, fontWeight: pw.FontWeight.bold),
          ),
        ),
        pw.SizedBox(height: 12),
        pw.Container(
          height: 132,
          alignment: pw.Alignment.center,
          child: _pdfSchemeWithPoints(
            part: part,
            records: sorted,
            overviewSvg: overviewSvg,
          ),
        ),
        pw.SizedBox(height: 10),
        pw.Table(
          border: pw.TableBorder.all(color: PdfColors.grey600, width: 0.4),
          columnWidths: <int, pw.TableColumnWidth>{
            0: const pw.FixedColumnWidth(28),
            1: const pw.FixedColumnWidth(82),
            2: const pw.FixedColumnWidth(135),
            3: const pw.FlexColumnWidth(),
          },
          children: <pw.TableRow>[
            pw.TableRow(
              decoration: const pw.BoxDecoration(
                color: PdfColor.fromInt(0xFFFAFAFA),
              ),
              children: <pw.Widget>[
                _pdfCell('#', bold: true, align: pw.TextAlign.center),
                _pdfCell(
                  '${labels.thickness}\n(${labels.unitMkm})',
                  bold: true,
                  align: pw.TextAlign.center,
                ),
                _pdfCell(
                  labels.metalBaseType,
                  bold: true,
                  align: pw.TextAlign.center,
                ),
                _pdfCell(
                  labels.comment,
                  bold: true,
                  align: pw.TextAlign.center,
                ),
              ],
            ),
            ...sorted.map(
              (ReportMeasurementRecord record) => pw.TableRow(
                children: <pw.Widget>[
                  _pdfCell('${record.pointNumber}', align: pw.TextAlign.center),
                  pw.Padding(
                    padding: const pw.EdgeInsets.symmetric(
                      horizontal: 4,
                      vertical: 5,
                    ),
                    child: pw.Row(
                      children: <pw.Widget>[
                        pw.Container(
                          width: 9,
                          height: 9,
                          decoration: pw.BoxDecoration(
                            shape: pw.BoxShape.circle,
                            color: _pdfColor(record.colorHex),
                          ),
                        ),
                        pw.SizedBox(width: 9),
                        pw.Text(
                          '${record.valueMicrons}',
                          style: const pw.TextStyle(fontSize: 9),
                        ),
                      ],
                    ),
                  ),
                  pw.Padding(
                    padding: const pw.EdgeInsets.symmetric(
                      horizontal: 6,
                      vertical: 4,
                    ),
                    child: _pdfMetalBadge(record.flags, labels),
                  ),
                  _pdfCell(_reportNote(record)),
                ],
              ),
            ),
          ],
        ),
      ],
    );
  }

  static pw.Widget _pdfSchemeWithPoints({
    required ReportPartTemplate? part,
    required List<ReportMeasurementRecord> records,
    required String overviewSvg,
  }) {
    if (part == null) {
      return pw.SvgImage(svg: overviewSvg, fit: pw.BoxFit.contain);
    }

    const double designWidth = 350;
    const double designHeight = 400;
    const double pointBadgeSize = 30;
    const double pointBadgeRadius = pointBadgeSize / 2;
    final Map<String, ReportMeasurementRecord> byPoint =
        <String, ReportMeasurementRecord>{
          for (final ReportMeasurementRecord record in records)
            record.pointId: record,
        };

    return pw.FittedBox(
      fit: pw.BoxFit.contain,
      child: pw.SizedBox(
        width: designWidth,
        height: designHeight,
        child: pw.Stack(
          children: <pw.Widget>[
            pw.Positioned(
              left: part.x,
              top: part.y,
              child: pw.SizedBox(
                width: designWidth,
                height: designHeight,
                child: pw.Transform.rotate(
                  angle: part.angle * 3.141592653589793 / 180,
                  alignment: pw.Alignment.center,
                  child: pw.Transform.scale(
                    scale: part.z,
                    alignment: pw.Alignment.center,
                    child: pw.Container(
                      width: designWidth,
                      height: designHeight,
                      alignment: pw.Alignment.center,
                      child: pw.SvgImage(
                        svg: overviewSvg,
                        fit: pw.BoxFit.contain,
                      ),
                    ),
                  ),
                ),
              ),
            ),
            ...part.points.map((ReportPointTemplate point) {
              final ReportMeasurementRecord? record = byPoint[point.id];
              final bool hasMeasurement = record != null;
              return pw.Positioned(
                left: point.x - pointBadgeRadius,
                top: point.y - pointBadgeRadius,
                child: pw.Container(
                  width: pointBadgeSize,
                  height: pointBadgeSize,
                  alignment: pw.Alignment.center,
                  decoration: pw.BoxDecoration(
                    shape: pw.BoxShape.circle,
                    color: hasMeasurement
                        ? _pdfColor(record.colorHex)
                        : PdfColors.white,
                    border: pw.Border.all(
                      color: hasMeasurement ? PdfColors.white : PdfColors.red,
                      width: 3,
                    ),
                  ),
                  child: pw.Text(
                    '${point.number}',
                    style: pw.TextStyle(
                      fontSize: 15,
                      fontWeight: pw.FontWeight.bold,
                      color: hasMeasurement
                          ? PdfColors.white
                          : PdfColors.blue800,
                    ),
                  ),
                ),
              );
            }),
          ],
        ),
      ),
    );
  }

  static pw.Widget _pdfLegend(_ExportText labels) {
    return pw.Column(
      crossAxisAlignment: pw.CrossAxisAlignment.start,
      children: <pw.Widget>[
        _pdfLegendRow(labels.nfeBadge, labels.nfeLegend, PdfColors.yellow),
        _pdfLegendRow(labels.znBadge, labels.znLegend, PdfColors.blue),
        _pdfLegendRow(labels.puttyBadge, labels.puttyLegend, PdfColors.red),
        _pdfLegendRow(labels.feBadge, labels.feLegend, PdfColors.black),
      ],
    );
  }

  static pw.Widget _pdfLegendRow(String badge, String text, PdfColor color) {
    return pw.Padding(
      padding: const pw.EdgeInsets.only(bottom: 5),
      child: pw.Row(
        children: <pw.Widget>[
          _pdfBadge(badge, color),
          pw.SizedBox(width: 18),
          pw.Text('- $text', style: const pw.TextStyle(fontSize: 9)),
        ],
      ),
    );
  }

  static pw.Widget _pdfSignature(
    ArchivedReport report,
    _ExportText labels, {
    pw.MemoryImage? expertPhoto,
  }) {
    return pw.Row(
      crossAxisAlignment: pw.CrossAxisAlignment.end,
      children: <pw.Widget>[
        pw.Expanded(
          child: pw.Column(
            crossAxisAlignment: pw.CrossAxisAlignment.start,
            children: <pw.Widget>[
              if (expertPhoto != null) ...<pw.Widget>[
                pw.Image(expertPhoto, width: 64, height: 64),
                pw.SizedBox(height: 6),
              ],
              pw.RichText(
                text: pw.TextSpan(
                  children: <pw.InlineSpan>[
                    pw.TextSpan(
                      text: '${labels.reportComposed} ',
                      style: pw.TextStyle(
                        fontSize: 10,
                        fontWeight: pw.FontWeight.bold,
                      ),
                    ),
                    pw.TextSpan(
                      text: _formatDate(report.createdAt).split(' ').first,
                      style: pw.TextStyle(
                        fontSize: 10,
                        fontWeight: pw.FontWeight.bold,
                      ),
                    ),
                  ],
                ),
              ),
              _pdfLine(labels.expertNameShort, report.expert),
              _pdfLine(labels.position, report.expert),
              _pdfLine(labels.deviceName, report.metadata.deviceName ?? '--'),
              _pdfLine(
                labels.serialNumber,
                report.metadata.deviceSerial ?? '--',
              ),
            ],
          ),
        ),
        pw.Container(
          width: 130,
          child: pw.Column(
            children: <pw.Widget>[
              pw.Divider(color: PdfColors.black, thickness: 0.6),
              pw.Text(labels.signature, style: const pw.TextStyle(fontSize: 6)),
            ],
          ),
        ),
      ],
    );
  }

  static pw.Widget _pdfLine(String label, String value) {
    return pw.RichText(
      text: pw.TextSpan(
        children: <pw.InlineSpan>[
          pw.TextSpan(
            text: '$label: ',
            style: pw.TextStyle(fontSize: 10, fontWeight: pw.FontWeight.bold),
          ),
          pw.TextSpan(
            text: value.trim().isEmpty ? '' : value,
            style: const pw.TextStyle(fontSize: 10),
          ),
        ],
      ),
    );
  }

  static pw.Widget _pdfCell(
    String text, {
    bool bold = false,
    pw.TextAlign align = pw.TextAlign.left,
  }) {
    return pw.Padding(
      padding: const pw.EdgeInsets.symmetric(horizontal: 5, vertical: 5),
      child: pw.Text(
        text,
        textAlign: align,
        style: pw.TextStyle(
          fontSize: 9,
          fontWeight: bold ? pw.FontWeight.bold : pw.FontWeight.normal,
        ),
      ),
    );
  }

  static pw.Widget _pdfMetalBadge(int flags, _ExportText labels) {
    final bool isFe = (flags & 0x02) == 0x02;
    final bool isNfe = (flags & 0x01) == 0x01;
    final bool isZn = (flags & 0x08) == 0x08;
    final bool isPutty = (flags & 0x04) == 0x04;

    if (isPutty) {
      return _pdfBadge(labels.puttyBadge, PdfColors.red);
    }
    if (isZn) {
      return _pdfBadge(labels.znBadge, PdfColors.blue);
    }
    if (isFe) {
      return _pdfBadge(labels.feBadge, PdfColors.black);
    }
    if (isNfe) {
      return _pdfBadge(labels.nfeBadge, PdfColors.yellow);
    }
    return pw.Text('--', style: const pw.TextStyle(fontSize: 9));
  }

  static pw.Widget _pdfBadge(String label, PdfColor color) {
    return pw.Container(
      padding: const pw.EdgeInsets.symmetric(horizontal: 4, vertical: 1.5),
      decoration: pw.BoxDecoration(
        color: color,
        borderRadius: pw.BorderRadius.circular(3),
      ),
      child: pw.Text(
        label,
        style: pw.TextStyle(
          color: PdfColors.white,
          fontSize: 8,
          fontWeight: pw.FontWeight.bold,
        ),
      ),
    );
  }

  static PdfColor _pdfColor(String colorHex) {
    final String normalized = colorHex.replaceAll('#', '');
    final int value = int.parse(
      normalized.length == 6 ? 'FF$normalized' : normalized,
      radix: 16,
    );
    final int red = (value >> 16) & 0xFF;
    final int green = (value >> 8) & 0xFF;
    final int blue = value & 0xFF;
    return PdfColor(red / 255, green / 255, blue / 255);
  }
}

class _ExportText {
  const _ExportText(this.language);

  final AppLanguage language;

  bool get _isEnglish => language == AppLanguage.english;

  String get report => _isEnglish ? 'REPORT' : '\u041e\u0422\u0427\u0415\u0422';
  String get reportTitleCase =>
      _isEnglish ? 'Report' : '\u041e\u0442\u0447\u0435\u0442';
  String get company => _isEnglish
      ? 'Company'
      : '\u041a\u043e\u043c\u043f\u0430\u043d\u0438\u044f';
  String get carData => _isEnglish
      ? 'Car data'
      : '\u0414\u0430\u043d\u043d\u044b\u0435 \u043e\u0431 \u0430\u0432\u0442\u043e\u043c\u043e\u0431\u0438\u043b\u0435';
  String get ownerInfo => _isEnglish
      ? 'Owner information'
      : '\u0418\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u044f \u043e \u0432\u043b\u0430\u0434\u0435\u043b\u044c\u0446\u0435';
  String get detailedMeasurements => _isEnglish
      ? 'Detailed measurements'
      : '\u041f\u043e\u0434\u0440\u043e\u0431\u043d\u044b\u0435 \u0438\u0437\u043c\u0435\u0440\u0435\u043d\u0438\u044f';
  String get brand => _isEnglish ? 'Brand' : '\u041c\u0430\u0440\u043a\u0430';
  String get model =>
      _isEnglish ? 'Model' : '\u041c\u043e\u0434\u0435\u043b\u044c';
  String get bodyType => _isEnglish
      ? 'Body type'
      : '\u0422\u0438\u043f \u043a\u0443\u0437\u043e\u0432\u0430';
  String get color => _isEnglish ? 'Color' : '\u0426\u0432\u0435\u0442';
  String get year => _isEnglish ? 'Year' : '\u0413\u043e\u0434';
  String get mileage =>
      _isEnglish ? 'Mileage' : '\u041f\u0440\u043e\u0431\u0435\u0433';
  String get plate => _isEnglish
      ? 'Plate'
      : '\u0413\u043e\u0441. \u043d\u043e\u043c\u0435\u0440';
  String get phone =>
      _isEnglish ? 'Phone' : '\u0422\u0435\u043b\u0435\u0444\u043e\u043d';
  String get ownerName => _isEnglish ? 'Name' : '\u0418\u043c\u044f';
  String get thickness =>
      _isEnglish ? 'Thickness' : '\u0422\u043e\u043b\u0449\u0438\u043d\u0430';
  String get unitMkm => _isEnglish ? 'µm' : '\u041c\u041a\u041c';
  String get metalType => _isEnglish
      ? 'Metal type'
      : '\u0422\u0438\u043f \u043c\u0435\u0442\u0430\u043b\u043b\u0430';
  String get notes => _isEnglish
      ? 'Notes'
      : '\u041f\u0440\u0438\u043c\u0435\u0447\u0430\u043d\u0438\u044f';
  String get comment => _isEnglish
      ? 'Comment'
      : '\u041a\u043e\u043c\u043c\u0435\u043d\u0442\u0430\u0440\u0438\u0439';
  String get metalBaseType => _isEnglish
      ? 'Base metal type'
      : '\u0422\u0438\u043f \u043c\u0435\u0442\u0430\u043b\u043b\u0430 \u043e\u0441\u043d\u043e\u0432\u044b';
  String get reportCreated => _isEnglish
      ? 'Report created'
      : '\u041e\u0442\u0447\u0435\u0442 \u0441\u043e\u0437\u0434\u0430\u043d';
  String get expert =>
      _isEnglish ? 'Expert' : '\u042d\u043a\u0441\u043f\u0435\u0440\u0442';
  String get deviceName => _isEnglish
      ? 'Device name'
      : '\u041d\u0430\u0437\u0432\u0430\u043d\u0438\u0435 \u0443\u0441\u0442\u0440\u043e\u0439\u0441\u0442\u0432\u0430';
  String get serialNumber => _isEnglish
      ? 'Serial number'
      : '\u0421\u0435\u0440\u0438\u0439\u043d\u044b\u0439 \u043d\u043e\u043c\u0435\u0440';
  String get page => _isEnglish ? 'Page' : '\u0421\u0442\u0440.';
  String get signature =>
      _isEnglish ? 'signature' : '\u043f\u043e\u0434\u043f\u0438\u0441\u044c';
  String get reportComposed => _isEnglish
      ? 'Report composed'
      : '\u041e\u0442\u0447\u0435\u0442 \u0441\u043e\u0441\u0442\u0430\u0432\u043b\u0435\u043d';
  String get expertNameShort => _isEnglish ? 'Full name' : '\u0424\u0418\u041e';
  String get position => _isEnglish
      ? 'Position'
      : '\u0414\u043e\u043b\u0436\u043d\u043e\u0441\u0442\u044c';
  String get nfeBadge => _isEnglish ? 'NFE' : '\u0426\u0412.\u041c\u0415\u0422';
  String get znBadge => _isEnglish ? 'ZINC' : '\u0426\u0418\u041d\u041a';
  String get puttyBadge => _isEnglish ? 'PUTTY' : '\u0428\u041f\u0410\u0422.';
  String get feBadge =>
      _isEnglish ? 'FE' : '\u0427\u0415\u0420\u041d.\u041c\u0415\u0422';
  String get nfeLegend => _isEnglish
      ? 'Non-ferrous metal base'
      : '\u041e\u0441\u043d\u043e\u0432\u0430 \u0438\u0437 \u0446\u0432\u0435\u0442\u043d\u043e\u0433\u043e \u043c\u0435\u0442\u0430\u043b\u043b\u0430';
  String get znLegend => _isEnglish
      ? 'Galvanizing sign'
      : '\u041f\u0440\u0438\u0437\u043d\u0430\u043a \u043e\u0446\u0438\u043d\u043a\u043e\u0432\u043a\u0438';
  String get puttyLegend => _isEnglish
      ? 'Ferromagnetic filler sign'
      : '\u041f\u0440\u0438\u0437\u043d\u0430\u043a \u0444\u0435\u0440\u0440\u043e\u043c\u0430\u0433\u043d\u0438\u0442\u043d\u043e\u0439 \u0448\u043f\u0430\u0442\u043b\u0435\u0432\u043a\u0438';
  String get feLegend => _isEnglish
      ? 'Black metal base'
      : '\u041e\u0441\u043d\u043e\u0432\u0430 \u0438\u0437 \u0447\u0435\u0440\u043d\u043e\u0433\u043e \u043c\u0435\u0442\u0430\u043b\u043b\u0430';
}
