import 'package:flutter/services.dart';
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
    final _PdfText labels = _PdfText(language);

    // Fonts with Cyrillic support (bundled as assets, no internet required).
    final pw.Font font = pw.Font.ttf(
      await rootBundle.load('assets/fonts/NotoSans-Regular.ttf'),
    );
    final pw.Font fontBold = pw.Font.ttf(
      await rootBundle.load('assets/fonts/NotoSans-Bold.ttf'),
    );

    final pw.Document doc = pw.Document(
      theme: pw.ThemeData.withFont(base: font, bold: fontBold),
    );

    final Map<String, List<ReportMeasurementRecord>> grouped = _groupByPart(
      report.measurements,
    );

    doc.addPage(
      pw.MultiPage(
        pageFormat: PdfPageFormat.a4,
        margin: const pw.EdgeInsets.symmetric(horizontal: 40, vertical: 40),
        footer: (pw.Context ctx) => _buildFooter(ctx, s, font, fontBold),
        build: (pw.Context ctx) {
          return <pw.Widget>[
            // ── Title ──────────────────────────────────────────────────────
            pw.Center(
              child: pw.Text(
                labels.report,
                style: _ts(font, fontBold, 22, fontWeight: pw.FontWeight.bold),
              ),
            ),
            pw.SizedBox(height: 6),
            pw.Divider(thickness: 1),
            pw.SizedBox(height: 10),

            // ── Company ────────────────────────────────────────────────────
            _labelValue(labels.company, report.company, font, fontBold, bold: true),
            pw.SizedBox(height: 12),

            // ── Car data ───────────────────────────────────────────────────
            _sectionHeader('${labels.carData}:', font, fontBold),
            pw.SizedBox(height: 6),
            _labelValue(labels.brand, report.brand, font, fontBold),
            _labelValue(labels.model, report.model, font, fontBold),
            _labelValue(labels.bodyType, report.carBody, font, fontBold),
            _labelValue(labels.color, report.metadata.color ?? '--', font, fontBold),
            _labelValue(labels.year, report.metadata.year ?? '--', font, fontBold),
            _labelValue(labels.mileage, report.metadata.mileage ?? '--', font, fontBold),
            _labelValue(labels.plate, report.metadata.plate ?? '--', font, fontBold),
            _labelValue('VIN', report.metadata.vin ?? '--', font, fontBold),
            pw.SizedBox(height: 12),

            // ── Owner information ──────────────────────────────────────────
            _sectionHeader('${labels.ownerInfo}:', font, fontBold),
            pw.SizedBox(height: 6),
            _labelValue(labels.phone, report.metadata.ownerPhone ?? '--', font, fontBold),
            _labelValue(labels.ownerName, report.metadata.ownerName ?? '--', font, fontBold),
            pw.SizedBox(height: 12),

            // ── Detailed measurements ──────────────────────────────────────
            _sectionHeader(labels.detailedMeasurements, font, fontBold),
            pw.SizedBox(height: 8),

            ...grouped.entries.expand((
              MapEntry<String, List<ReportMeasurementRecord>> entry,
            ) {
              if (entry.value.isEmpty) {
                return <pw.Widget>[];
              }
              final List<ReportMeasurementRecord> sorted =
                  List<ReportMeasurementRecord>.from(entry.value)..sort(
                    (ReportMeasurementRecord a, ReportMeasurementRecord b) =>
                        a.pointNumber.compareTo(b.pointNumber),
                  );
              return <pw.Widget>[
                _partHeader(entry.key, font, fontBold),
                pw.SizedBox(height: 4),
                _measurementTable(sorted, labels, language, font, fontBold),
                pw.SizedBox(height: 16),
              ];
            }),

            // ── Legend ─────────────────────────────────────────────────────
            pw.SizedBox(height: 4),
            _legendRow('FE', labels.fe, PdfColors.blue200, font, fontBold),
            pw.SizedBox(height: 3),
            _legendRow('NFE', labels.nfe, PdfColors.orange200, font, fontBold),
            pw.SizedBox(height: 3),
            _legendRow('ZN', labels.zn, PdfColors.green200, font, fontBold),
            pw.SizedBox(height: 3),
            _legendRow('P', labels.putty, PdfColors.red200, font, fontBold),
            pw.SizedBox(height: 14),

            // ── Comment ────────────────────────────────────────────────────
            if ((report.metadata.comment ?? '').isNotEmpty) ...<pw.Widget>[
              _sectionHeader('${s.reportCommentField}:', font, fontBold),
              pw.SizedBox(height: 4),
              pw.Text(
                report.metadata.comment ?? '',
                style: _ts(font, fontBold, 11),
              ),
              pw.SizedBox(height: 12),
            ],

            // ── Report meta ────────────────────────────────────────────────
            pw.Divider(thickness: 0.5),
            pw.SizedBox(height: 6),
            _labelValue(labels.reportCreated, _formatDate(report.createdAt), font, fontBold),
            _labelValue(labels.expert, report.expert, font, fontBold),
            _labelValue(labels.deviceName, report.metadata.deviceName ?? '--', font, fontBold),
            _labelValue(
              labels.serialNumber,
              report.metadata.deviceSerial ?? '--',
              font,
              fontBold,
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
    final _PdfText labels = _PdfText(language);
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

  // ─── Private helpers ──────────────────────────────────────────────────────

  // Creates a TextStyle with fonts always explicitly set to avoid null-font
  // crashes in the pdf library when theme inheritance fails to propagate.
  static pw.TextStyle _ts(
    pw.Font font,
    pw.Font fontBold,
    double fontSize, {
    pw.FontWeight fontWeight = pw.FontWeight.normal,
    PdfColor? color,
  }) {
    return pw.TextStyle(
      fontNormal: font,
      fontBold: fontBold,
      fontItalic: font,
      fontBoldItalic: fontBold,
      fontSize: fontSize,
      fontWeight: fontWeight,
      color: color,
    );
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

  static pw.Widget _labelValue(
    String label,
    String value,
    pw.Font font,
    pw.Font fontBold, {
    bool bold = false,
  }) {
    final pw.TextStyle style = bold
        ? _ts(font, fontBold, 11, fontWeight: pw.FontWeight.bold)
        : _ts(font, fontBold, 11);
    return pw.Padding(
      padding: const pw.EdgeInsets.only(bottom: 3),
      child: pw.Row(
        crossAxisAlignment: pw.CrossAxisAlignment.start,
        children: <pw.Widget>[
          pw.SizedBox(
            width: 130,
            child: pw.Text('$label:', style: style),
          ),
          pw.Expanded(
            child: pw.Text(value, style: style),
          ),
        ],
      ),
    );
  }

  static pw.Widget _sectionHeader(String text, pw.Font font, pw.Font fontBold) {
    return pw.Text(
      text,
      style: _ts(font, fontBold, 13, fontWeight: pw.FontWeight.bold),
    );
  }

  static pw.Widget _partHeader(String name, pw.Font font, pw.Font fontBold) {
    return pw.Container(
      width: double.infinity,
      padding: const pw.EdgeInsets.symmetric(vertical: 5, horizontal: 8),
      decoration: const pw.BoxDecoration(color: PdfColors.grey300),
      child: pw.Text(
        name,
        textAlign: pw.TextAlign.center,
        style: _ts(font, fontBold, 12, fontWeight: pw.FontWeight.bold),
      ),
    );
  }

  static pw.Widget _measurementTable(
    List<ReportMeasurementRecord> records,
    _PdfText labels,
    AppLanguage language,
    pw.Font font,
    pw.Font fontBold,
  ) {
    final pw.TextStyle headerStyle =
        _ts(font, fontBold, 10, fontWeight: pw.FontWeight.bold);
    final pw.TextStyle cellStyle = _ts(font, fontBold, 10);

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
            _cell('${labels.thickness}\n(${labels.unitMkm})', headerStyle),
            _cell(labels.metalType, headerStyle),
            _cell(labels.notes, headerStyle),
          ],
        ),
        ...records.map((ReportMeasurementRecord rec) {
          final String metalStr = _metalTypeLabel(rec.flags, language);
          return pw.TableRow(
            children: <pw.Widget>[
              _cellWithDot(rec.pointNumber.toString(), rec.colorHex, cellStyle),
              _cell(rec.valueMicrons.toString(), cellStyle),
              _cell(metalStr, cellStyle),
              _cell(_reportNote(rec), cellStyle),
            ],
          );
        }),
      ],
    );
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
    pw.Font font,
    pw.Font fontBold,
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
            style: _ts(font, fontBold, 9, fontWeight: pw.FontWeight.bold),
          ),
        ),
        pw.SizedBox(width: 8),
        pw.Text(description, style: _ts(font, fontBold, 10)),
      ],
    );
  }

  static pw.Widget _buildFooter(
    pw.Context ctx,
    AppStrings s,
    pw.Font font,
    pw.Font fontBold,
  ) {
    return pw.Align(
      alignment: pw.Alignment.centerRight,
      child: pw.Text(
        '${_PdfText(s.language).pageNum} ${ctx.pageNumber}',
        style: _ts(font, fontBold, 9, color: PdfColors.grey600),
      ),
    );
  }

  static String _metalTypeLabel(int flags, AppLanguage language) {
    final bool isFe = (flags & 0x02) == 0x02;
    final bool isNfe = (flags & 0x01) == 0x01;
    if (isFe) {
      return language == AppLanguage.russian ? 'ЧЕРНЫЙ МЕТАЛЛ' : 'FERROUS METAL';
    }
    if (isNfe) {
      return language == AppLanguage.russian
          ? 'ЦВЕТНОЙ МЕТАЛЛ'
          : 'NON-FERROUS METAL';
    }
    return '--';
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

class _PdfText {
  const _PdfText(this.language);

  final AppLanguage language;

  bool get _isEnglish => language == AppLanguage.english;

  String get report => _isEnglish ? 'REPORT' : 'ОТЧЕТ';
  String get company => _isEnglish
      ? 'Company'
      : 'Компания';
  String get carData => _isEnglish
      ? 'Car data'
      : 'Данные об автомобиле';
  String get ownerInfo => _isEnglish
      ? 'Owner information'
      : 'Информация о владельце';
  String get detailedMeasurements => _isEnglish
      ? 'Detailed measurements'
      : 'Подробные измерения';
  String get brand => _isEnglish ? 'Brand' : 'Марка';
  String get model =>
      _isEnglish ? 'Model' : 'Модель';
  String get bodyType => _isEnglish
      ? 'Body type'
      : 'Тип кузова';
  String get color => _isEnglish ? 'Color' : 'Цвет';
  String get year => _isEnglish ? 'Year' : 'Год';
  String get mileage =>
      _isEnglish ? 'Mileage' : 'Пробег';
  String get plate => _isEnglish
      ? 'Plate'
      : 'Гос. номер';
  String get phone =>
      _isEnglish ? 'Phone' : 'Телефон';
  String get ownerName => _isEnglish ? 'Name' : 'Имя';
  String get thickness =>
      _isEnglish ? 'Thickness' : 'Толщина';
  String get unitMkm => _isEnglish ? 'MKM' : 'МКМ';
  String get metalType => _isEnglish
      ? 'Metal type'
      : 'Тип металла';
  String get notes => _isEnglish
      ? 'Notes'
      : 'Примечания';
  String get reportCreated => _isEnglish
      ? 'Report created'
      : 'Отчет создан';
  String get expert =>
      _isEnglish ? 'Expert' : 'Эксперт';
  String get deviceName => _isEnglish
      ? 'Device name'
      : 'Название устройства';
  String get serialNumber => _isEnglish
      ? 'Serial number'
      : 'Серийный номер';
  String get fe => _isEnglish
      ? 'FE (ferrous metal)'
      : 'FE (черный металл)';
  String get nfe => _isEnglish
      ? 'NFE (non-ferrous metal)'
      : 'NFE (цветной металл)';
  String get zn => _isEnglish
      ? 'ZN (galvanized)'
      : 'ZN (оцинкованный)';
  String get putty => _isEnglish
      ? 'Putty / filler detected'
      : 'Обнаружена шпатлевка';
  String get pageNum =>
      _isEnglish ? 'Page' : 'Страница';
}
