import 'dart:convert';
import 'dart:io';

import 'package:path_provider/path_provider.dart';

import '../models/app_models.dart';

class ReportArchiveStorageService {
  static const String _fileName = 'report_archive.json';

  static Future<List<ArchivedReport>> loadReports() async {
    try {
      final File file = await _archiveFile();
      if (!await file.exists()) {
        return <ArchivedReport>[];
      }
      final String raw = await file.readAsString();
      if (raw.trim().isEmpty) {
        return <ArchivedReport>[];
      }
      final List<dynamic> decoded = jsonDecode(raw) as List<dynamic>;
      return decoded
          .cast<Map<String, dynamic>>()
          .map<ArchivedReport>(_reportFromJson)
          .toList(growable: false);
    } catch (_) {
      return <ArchivedReport>[];
    }
  }

  static Future<void> saveReports(List<ArchivedReport> reports) async {
    final File file = await _archiveFile();
    final String encoded = jsonEncode(
      reports.map<Map<String, dynamic>>(_reportToJson).toList(growable: false),
    );
    await file.writeAsString(encoded, flush: true);
  }

  static Future<File> _archiveFile() async {
    final Directory dir = await getApplicationDocumentsDirectory();
    return File('${dir.path}${Platform.pathSeparator}$_fileName');
  }

  static Map<String, dynamic> _reportToJson(ArchivedReport report) {
    return <String, dynamic>{
      'id': report.id,
      'title': report.title,
      'brand': report.brand,
      'model': report.model,
      'carBody': report.carBody,
      'company': report.company,
      'expert': report.expert,
      'companyLogoPath': report.companyLogoPath,
      'expertPhotoPath': report.expertPhotoPath,
      'createdAt': report.createdAt.toIso8601String(),
      'metadata': _metadataToJson(report.metadata),
      'template': _templateToJson(report.template),
      'measurements': report.measurements
          .map<Map<String, dynamic>>(_measurementToJson)
          .toList(growable: false),
    };
  }

  static ArchivedReport _reportFromJson(Map<String, dynamic> json) {
    return ArchivedReport(
      id: json['id'] as int? ?? 0,
      title: json['title'] as String? ?? '',
      brand: json['brand'] as String? ?? '',
      model: json['model'] as String? ?? '',
      carBody: json['carBody'] as String? ?? '',
      company: json['company'] as String? ?? '',
      expert: json['expert'] as String? ?? '',
      companyLogoPath: json['companyLogoPath'] as String?,
      expertPhotoPath: json['expertPhotoPath'] as String?,
      createdAt: DateTime.tryParse(json['createdAt'] as String? ?? '') ??
          DateTime.fromMillisecondsSinceEpoch(0),
      metadata: _metadataFromJson(json['metadata'] as Map<String, dynamic>?),
      template: _templateFromJson(json['template'] as Map<String, dynamic>?),
      measurements: (json['measurements'] as List<dynamic>? ?? <dynamic>[])
          .cast<Map<String, dynamic>>()
          .map<ReportMeasurementRecord>(_measurementFromJson)
          .toList(growable: false),
    );
  }

  static Map<String, dynamic> _metadataToJson(ReportMetadata metadata) {
    return <String, dynamic>{
      'reportName': metadata.reportName,
      'color': metadata.color,
      'mileage': metadata.mileage,
      'plate': metadata.plate,
      'vin': metadata.vin,
      'year': metadata.year,
      'ownerPhone': metadata.ownerPhone,
      'ownerName': metadata.ownerName,
      'comment': metadata.comment,
      'deviceName': metadata.deviceName,
      'deviceSerial': metadata.deviceSerial,
    };
  }

  static ReportMetadata _metadataFromJson(Map<String, dynamic>? json) {
    return ReportMetadata(
      reportName: json?['reportName'] as String?,
      color: json?['color'] as String?,
      mileage: json?['mileage'] as String?,
      plate: json?['plate'] as String?,
      vin: json?['vin'] as String?,
      year: json?['year'] as String?,
      ownerPhone: json?['ownerPhone'] as String?,
      ownerName: json?['ownerName'] as String?,
      comment: json?['comment'] as String?,
      deviceName: json?['deviceName'] as String?,
      deviceSerial: json?['deviceSerial'] as String?,
    );
  }

  static Map<String, dynamic> _templateToJson(ReportBodyTemplate template) {
    return <String, dynamic>{
      'bodyId': template.bodyId,
      'label': template.label,
      'bounds': <String, dynamic>{
        'minX': template.bounds.minX,
        'maxX': template.bounds.maxX,
        'minY': template.bounds.minY,
        'maxY': template.bounds.maxY,
      },
      'parts': template.parts
          .map<Map<String, dynamic>>((ReportPartTemplate part) {
            return <String, dynamic>{
              'id': part.id,
              'bodyId': part.bodyId,
              'nameKey': part.nameKey,
              'label': part.label,
              'partName': part.partName,
              'hideName': part.hideName,
              'x': part.x,
              'y': part.y,
              'z': part.z,
              'angle': part.angle,
              'isPart': part.isPart,
              'order': part.order,
              'side': part.side,
              'points': part.points
                  .map<Map<String, dynamic>>((ReportPointTemplate point) {
                    return <String, dynamic>{
                      'id': point.id,
                      'number': point.number,
                      'x': point.x,
                      'y': point.y,
                    };
                  })
                  .toList(growable: false),
            };
          })
          .toList(growable: false),
    };
  }

  static ReportBodyTemplate _templateFromJson(Map<String, dynamic>? json) {
    final Map<String, dynamic> bounds =
        json?['bounds'] as Map<String, dynamic>? ?? <String, dynamic>{};
    final List<dynamic> parts = json?['parts'] as List<dynamic>? ?? <dynamic>[];
    return ReportBodyTemplate(
      bodyId: json?['bodyId'] as String? ?? '',
      label: json?['label'] as String? ?? '',
      bounds: ReportBodyBounds(
        minX: (bounds['minX'] as num? ?? 0).toDouble(),
        maxX: (bounds['maxX'] as num? ?? 0).toDouble(),
        minY: (bounds['minY'] as num? ?? 0).toDouble(),
        maxY: (bounds['maxY'] as num? ?? 0).toDouble(),
      ),
      parts: parts.cast<Map<String, dynamic>>().map<ReportPartTemplate>((
        Map<String, dynamic> part,
      ) {
        final List<dynamic> points = part['points'] as List<dynamic>? ?? <dynamic>[];
        return ReportPartTemplate(
          id: part['id'] as String? ?? '',
          bodyId: part['bodyId'] as String? ?? '',
          nameKey: part['nameKey'] as String? ?? '',
          label: part['label'] as String? ?? '',
          partName: part['partName'] as String? ?? '',
          hideName: part['hideName'] as String? ?? '',
          x: (part['x'] as num? ?? 0).toDouble(),
          y: (part['y'] as num? ?? 0).toDouble(),
          z: (part['z'] as num? ?? 0).toDouble(),
          angle: (part['angle'] as num? ?? 0).toDouble(),
          isPart: part['isPart'] as bool? ?? false,
          order: part['order'] as int? ?? 0,
          side: part['side'] as String? ?? '',
          points: points.cast<Map<String, dynamic>>().map<ReportPointTemplate>((
            Map<String, dynamic> point,
          ) {
            return ReportPointTemplate(
              id: point['id'] as String? ?? '',
              number: point['number'] as int? ?? 0,
              x: (point['x'] as num? ?? 0).toDouble(),
              y: (point['y'] as num? ?? 0).toDouble(),
            );
          }).toList(growable: false),
        );
      }).toList(growable: false),
    );
  }

  static Map<String, dynamic> _measurementToJson(ReportMeasurementRecord record) {
    return <String, dynamic>{
      'partId': record.partId,
      'partLabel': record.partLabel,
      'pointId': record.pointId,
      'pointNumber': record.pointNumber,
      'valueMicrons': record.valueMicrons,
      'flags': record.flags,
      'metalType': record.metalType,
      'statusMessage': record.statusMessage,
      'colorHex': record.colorHex,
      'measuredAt': record.measuredAt.toIso8601String(),
      'note': record.note,
    };
  }

  static ReportMeasurementRecord _measurementFromJson(Map<String, dynamic> json) {
    return ReportMeasurementRecord(
      partId: json['partId'] as String? ?? '',
      partLabel: json['partLabel'] as String? ?? '',
      pointId: json['pointId'] as String? ?? '',
      pointNumber: json['pointNumber'] as int? ?? 0,
      valueMicrons: json['valueMicrons'] as int? ?? 0,
      flags: json['flags'] as int? ?? 0,
      metalType: json['metalType'] as String? ?? '',
      statusMessage: json['statusMessage'] as String? ?? '',
      colorHex: json['colorHex'] as String? ?? '#FFFFFF',
      measuredAt: DateTime.tryParse(json['measuredAt'] as String? ?? '') ??
          DateTime.fromMillisecondsSinceEpoch(0),
      note: json['note'] as String? ?? '',
    );
  }
}
