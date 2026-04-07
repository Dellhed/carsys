import 'dart:convert';

import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

import '../app_settings.dart';
import '../models/app_models.dart';

class ReportCatalog {
  const ReportCatalog({
    required this.brands,
    required this.bodies,
  });

  final List<ReportBrand> brands;
  final List<CarBodyOption> bodies;
}

class ReportCatalogLoader {
  static Future<ReportCatalog> load(AppLanguage language) async {
    final String raw = await rootBundle.loadString('assets/data/report_catalog.json');
    final List<dynamic> decoded = jsonDecode(raw) as List<dynamic>;
    final List<ReportBrand> brands = decoded
        .cast<Map<String, dynamic>>()
        .map<ReportBrand>((Map<String, dynamic> item) {
          final List<dynamic> modelsRaw =
              item['models'] as List<dynamic>? ?? <dynamic>[];
          return ReportBrand(
            name: item['name'] as String? ?? '',
            models: modelsRaw.cast<Map<String, dynamic>>().map<ReportModel>((
              Map<String, dynamic> model,
            ) {
              final String bodyKey = model['body'] as String? ?? 'Sedan';
              return ReportModel(
                name: model['name'] as String? ?? '',
                defaultBodyId: _bodyIdFromKey(bodyKey),
              );
            }).toList(growable: false),
          );
        })
        .toList(growable: false);

    return ReportCatalog(
      brands: brands,
      bodies: buildCarBodyOptions(language),
    );
  }

  static List<CarBodyOption> buildCarBodyOptions(AppLanguage language) {
    final bool isEnglish = language == AppLanguage.english;
    return <CarBodyOption>[
      CarBodyOption(
        id: 'suv',
        name: isEnglish ? 'SUV' : 'Внедорожник',
        icon: Icons.airport_shuttle_outlined,
      ),
      CarBodyOption(
        id: 'minivan',
        name: isEnglish ? 'Minivan' : 'Минивэн',
        icon: Icons.directions_bus_outlined,
      ),
      CarBodyOption(
        id: 'microvan',
        name: isEnglish ? 'Microvan' : 'Микровэн',
        icon: Icons.local_shipping_outlined,
      ),
      CarBodyOption(
        id: 'sedan',
        name: isEnglish ? 'Sedan' : 'Седан',
        icon: Icons.directions_car,
      ),
      CarBodyOption(
        id: 'coupe',
        name: isEnglish ? 'Coupe' : 'Купе',
        icon: Icons.directions_car_filled_outlined,
      ),
      CarBodyOption(
        id: 'hatchback',
        name: isEnglish ? 'Hatchback' : 'Хэтчбек',
        icon: Icons.time_to_leave_outlined,
      ),
      CarBodyOption(
        id: 'liftback',
        name: isEnglish ? 'Liftback' : 'Лифтбек',
        icon: Icons.directions_car_filled_outlined,
      ),
      CarBodyOption(
        id: 'station_wagon',
        name: isEnglish ? 'Station Wagon' : 'Универсал',
        icon: Icons.local_taxi_outlined,
      ),
      CarBodyOption(
        id: 'pickup_4_doors',
        name: isEnglish ? 'Pickup 4 Doors' : 'Пикап 4 двери',
        icon: Icons.fire_truck_outlined,
      ),
      CarBodyOption(
        id: 'pickup_2_doors',
        name: isEnglish ? 'Pickup 2 Doors' : 'Пикап 2 двери',
        icon: Icons.fire_truck,
      ),
      CarBodyOption(
        id: 'van',
        name: isEnglish ? 'Van' : 'Фургон',
        icon: Icons.airport_shuttle,
      ),
      CarBodyOption(
        id: 'cabriolet',
        name: isEnglish ? 'Cabriolet' : 'Кабриолет',
        icon: Icons.directions_car_filled,
      ),
    ];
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
      _ => 'sedan',
    };
  }
}
