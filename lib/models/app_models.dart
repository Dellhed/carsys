import 'package:flutter/material.dart';

class ReportBrand {
  const ReportBrand({
    required this.name,
    required this.models,
  });

  final String name;
  final List<ReportModel> models;
}

class ReportModel {
  const ReportModel({
    required this.name,
    required this.defaultBodyId,
  });

  final String name;
  final String defaultBodyId;
}

class CarBodyOption {
  const CarBodyOption({
    required this.id,
    required this.name,
    required this.icon,
  });

  final String id;
  final String name;
  final IconData icon;
}

class NamedOption {
  const NamedOption(this.name);

  final String name;
}

class ReportDraft {
  const ReportDraft({
    this.brand,
    this.model,
    this.carBody,
    this.company,
    this.expert,
  });

  final String? brand;
  final String? model;
  final CarBodyOption? carBody;
  final String? company;
  final String? expert;

  bool get isComplete =>
      brand != null &&
      model != null &&
      carBody != null &&
      company != null &&
      expert != null;

  ReportDraft copyWith({
    String? brand,
    bool clearBrand = false,
    String? model,
    bool clearModel = false,
    CarBodyOption? carBody,
    bool clearBody = false,
    String? company,
    bool clearCompany = false,
    String? expert,
    bool clearExpert = false,
  }) {
    return ReportDraft(
      brand: clearBrand ? null : (brand ?? this.brand),
      model: clearModel ? null : (model ?? this.model),
      carBody: clearBody ? null : (carBody ?? this.carBody),
      company: clearCompany ? null : (company ?? this.company),
      expert: clearExpert ? null : (expert ?? this.expert),
    );
  }
}

class ArchivedReport {
  const ArchivedReport({
    required this.id,
    required this.title,
    required this.brand,
    required this.model,
    required this.carBody,
    required this.company,
    required this.expert,
    required this.createdAt,
    required this.measurementCount,
    required this.lastValueMm,
    required this.statusMessage,
  });

  final int id;
  final String title;
  final String brand;
  final String model;
  final String carBody;
  final String company;
  final String expert;
  final DateTime createdAt;
  final int measurementCount;
  final double lastValueMm;
  final String statusMessage;
}

class DeviceSnapshot {
  const DeviceSnapshot({
    required this.serialNumber,
    required this.batteryVoltage,
    required this.modeLabel,
    required this.turboEnabled,
    required this.continuousEnabled,
  });

  final String serialNumber;
  final String batteryVoltage;
  final String modeLabel;
  final bool turboEnabled;
  final bool continuousEnabled;
}
