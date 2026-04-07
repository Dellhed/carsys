import 'dart:convert';

import 'package:flutter/services.dart';

import '../app_settings.dart';
import '../models/app_models.dart';

class ReportBodyTemplateLoader {
  static Future<List<ReportBodyTemplate>> load(AppLanguage language) async {
    final String raw =
        await rootBundle.loadString('assets/data/report_body_templates.json');
    final List<dynamic> decoded = jsonDecode(raw) as List<dynamic>;
    return decoded.cast<Map<String, dynamic>>().map<ReportBodyTemplate>((
      Map<String, dynamic> item,
    ) {
      final List<dynamic> partsRaw = item['parts'] as List<dynamic>? ?? <dynamic>[];
      return ReportBodyTemplate(
        bodyId: _bodyIdFromKey(item['bodyKey'] as String? ?? ''),
        label: _labelOf(
          language,
          item['bodyLabelEn'] as String?,
          item['bodyLabelRu'] as String?,
        ),
        bounds: ReportBodyBounds(
          minX: ((item['bounds'] as Map<String, dynamic>)['minX'] as num).toDouble(),
          maxX: ((item['bounds'] as Map<String, dynamic>)['maxX'] as num).toDouble(),
          minY: ((item['bounds'] as Map<String, dynamic>)['minY'] as num).toDouble(),
          maxY: ((item['bounds'] as Map<String, dynamic>)['maxY'] as num).toDouble(),
        ),
        parts: partsRaw.cast<Map<String, dynamic>>().map<ReportPartTemplate>((
          Map<String, dynamic> part,
        ) {
          final List<dynamic> pointsRaw =
              part['points'] as List<dynamic>? ?? <dynamic>[];
          return ReportPartTemplate(
            id: part['id'] as String? ?? '',
            bodyId: _bodyIdFromKey(part['bodyKey'] as String? ?? ''),
            nameKey: part['nameKey'] as String? ?? '',
            label: _labelOf(
              language,
              part['labelEn'] as String?,
              part['labelRu'] as String?,
            ),
            partName: part['partName'] as String? ?? '',
            hideName: part['hideName'] as String? ?? '',
            x: (part['x'] as num).toDouble(),
            y: (part['y'] as num).toDouble(),
            z: (part['z'] as num).toDouble(),
            angle: (part['angle'] as num).toDouble(),
            isPart: part['isPart'] as bool? ?? false,
            order: part['order'] as int? ?? 0,
            side: part['side'] as String? ?? '',
            points: pointsRaw.cast<Map<String, dynamic>>().map<ReportPointTemplate>((
              Map<String, dynamic> point,
            ) {
              return ReportPointTemplate(
                id: point['id'] as String? ?? '',
                number: point['number'] as int? ?? 0,
                x: (point['x'] as num).toDouble(),
                y: (point['y'] as num).toDouble(),
              );
            }).toList(growable: false),
          );
        }).toList(growable: false),
      );
    }).toList(growable: false);
  }

  static ReportBodyTemplate? findByBodyId(
    List<ReportBodyTemplate> templates,
    String bodyId,
  ) {
    return templates.cast<ReportBodyTemplate?>().firstWhere(
      (ReportBodyTemplate? item) => item?.bodyId == bodyId,
      orElse: () => null,
    );
  }

  static String _labelOf(
    AppLanguage language,
    String? english,
    String? russian,
  ) {
    if (language == AppLanguage.english) {
      return english ?? russian ?? '';
    }
    return russian ?? english ?? '';
  }

  static String _bodyIdFromKey(String key) {
    return switch (key) {
      'SUV' => 'suv',
      'Minivan' => 'minivan',
      'Microvan' => 'microvan',
      'Sedan' => 'sedan',
      'Coupe' => 'coupe',
      'Hatchback' => 'hatchback',
      'Liftback' => 'liftback',
      'StationWagon' => 'station_wagon',
      'Pickup_4_Doors' => 'pickup_4_doors',
      'Pickup_2_Doors' => 'pickup_2_doors',
      'Van' => 'van',
      'Cabriolet' => 'cabriolet',
      _ => key.toLowerCase(),
    };
  }
}
