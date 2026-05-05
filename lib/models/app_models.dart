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
  const NamedOption(this.name, {this.imagePath});

  final String name;
  final String? imagePath;

  NamedOption copyWith({
    String? name,
    String? imagePath,
    bool clearImagePath = false,
  }) {
    return NamedOption(
      name ?? this.name,
      imagePath: clearImagePath ? null : (imagePath ?? this.imagePath),
    );
  }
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

class ReportBodyTemplate {
  const ReportBodyTemplate({
    required this.bodyId,
    required this.label,
    required this.bounds,
    required this.parts,
  });

  final String bodyId;
  final String label;
  final ReportBodyBounds bounds;
  final List<ReportPartTemplate> parts;
}

class ReportBodyBounds {
  const ReportBodyBounds({
    required this.minX,
    required this.maxX,
    required this.minY,
    required this.maxY,
  });

  final double minX;
  final double maxX;
  final double minY;
  final double maxY;
}

class ReportPartTemplate {
  const ReportPartTemplate({
    required this.id,
    required this.bodyId,
    required this.nameKey,
    required this.label,
    required this.partName,
    required this.hideName,
    required this.x,
    required this.y,
    required this.z,
    required this.angle,
    required this.isPart,
    required this.order,
    required this.side,
    required this.points,
  });

  final String id;
  final String bodyId;
  final String nameKey;
  final String label;
  final String partName;
  final String hideName;
  final double x;
  final double y;
  final double z;
  final double angle;
  final bool isPart;
  final int order;
  final String side;
  final List<ReportPointTemplate> points;
}

class ReportPointTemplate {
  const ReportPointTemplate({
    required this.id,
    required this.number,
    required this.x,
    required this.y,
  });

  final String id;
  final int number;
  final double x;
  final double y;
}

class ReportMetadata {
  const ReportMetadata({
    this.reportName,
    this.color,
    this.mileage,
    this.plate,
    this.vin,
    this.year,
    this.ownerPhone,
    this.ownerName,
    this.comment,
    this.deviceName,
    this.deviceSerial,
  });

  final String? reportName;
  final String? color;
  final String? mileage;
  final String? plate;
  final String? vin;
  final String? year;
  final String? ownerPhone;
  final String? ownerName;
  final String? comment;
  final String? deviceName;
  final String? deviceSerial;

  ReportMetadata copyWith({
    String? reportName,
    String? color,
    String? mileage,
    String? plate,
    String? vin,
    String? year,
    String? ownerPhone,
    String? ownerName,
    String? comment,
    String? deviceName,
    String? deviceSerial,
  }) {
    return ReportMetadata(
      reportName: reportName ?? this.reportName,
      color: color ?? this.color,
      mileage: mileage ?? this.mileage,
      plate: plate ?? this.plate,
      vin: vin ?? this.vin,
      year: year ?? this.year,
      ownerPhone: ownerPhone ?? this.ownerPhone,
      ownerName: ownerName ?? this.ownerName,
      comment: comment ?? this.comment,
      deviceName: deviceName ?? this.deviceName,
      deviceSerial: deviceSerial ?? this.deviceSerial,
    );
  }
}

class ReportMeasurementRecord {
  const ReportMeasurementRecord({
    required this.partId,
    required this.partLabel,
    required this.pointId,
    required this.pointNumber,
    required this.valueMicrons,
    required this.flags,
    required this.metalType,
    required this.statusMessage,
    required this.colorHex,
    required this.measuredAt,
    this.note = '',
  });

  final String partId;
  final String partLabel;
  final String pointId;
  final int pointNumber;
  final int valueMicrons;
  final int flags;
  final String metalType;
  final String statusMessage;
  final String colorHex;
  final DateTime measuredAt;
  final String note;

  double get valueMm => valueMicrons / 1000;
}

class ActiveReportSession {
  const ActiveReportSession({
    required this.id,
    required this.draft,
    required this.template,
    required this.metadata,
    required this.createdAt,
    required this.measurements,
    this.selectedPartId,
    this.selectedPointId,
  });

  final int id;
  final ReportDraft draft;
  final ReportBodyTemplate template;
  final ReportMetadata metadata;
  final DateTime createdAt;
  final List<ReportMeasurementRecord> measurements;
  final String? selectedPartId;
  final String? selectedPointId;

  ActiveReportSession copyWith({
    ReportDraft? draft,
    ReportBodyTemplate? template,
    ReportMetadata? metadata,
    DateTime? createdAt,
    List<ReportMeasurementRecord>? measurements,
    String? selectedPartId,
    bool clearSelectedPart = false,
    String? selectedPointId,
    bool clearSelectedPoint = false,
  }) {
    return ActiveReportSession(
      id: id,
      draft: draft ?? this.draft,
      template: template ?? this.template,
      metadata: metadata ?? this.metadata,
      createdAt: createdAt ?? this.createdAt,
      measurements: measurements ?? this.measurements,
      selectedPartId:
          clearSelectedPart ? null : (selectedPartId ?? this.selectedPartId),
      selectedPointId:
          clearSelectedPoint ? null : (selectedPointId ?? this.selectedPointId),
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
    required this.metadata,
    required this.template,
    required this.measurements,
    this.companyLogoPath,
    this.expertPhotoPath,
  });

  final int id;
  final String title;
  final String brand;
  final String model;
  final String carBody;
  final String company;
  final String expert;
  final String? companyLogoPath;
  final String? expertPhotoPath;
  final DateTime createdAt;
  final ReportMetadata metadata;
  final ReportBodyTemplate template;
  final List<ReportMeasurementRecord> measurements;

  int get measurementCount => measurements.length;

  double get lastValueMm =>
      measurements.isEmpty ? 0 : measurements.last.valueMicrons / 1000;

  String get statusMessage =>
      measurements.isEmpty ? 'No measurements yet' : measurements.last.statusMessage;

  ArchivedReport copyWith({
    String? title,
    ReportMetadata? metadata,
    List<ReportMeasurementRecord>? measurements,
    String? companyLogoPath,
    String? expertPhotoPath,
  }) {
    return ArchivedReport(
      id: id,
      title: title ?? this.title,
      brand: brand,
      model: model,
      carBody: carBody,
      company: company,
      expert: expert,
      companyLogoPath: companyLogoPath ?? this.companyLogoPath,
      expertPhotoPath: expertPhotoPath ?? this.expertPhotoPath,
      createdAt: createdAt,
      metadata: metadata ?? this.metadata,
      template: template,
      measurements: measurements ?? this.measurements,
    );
  }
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
