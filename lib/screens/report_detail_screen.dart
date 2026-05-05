import 'dart:async';

import 'dart:io';

import 'package:flutter/material.dart';

import '../app_settings.dart';
import '../models/app_models.dart';
import '../services/report_export_service.dart';

class ReportDetailScreen extends StatefulWidget {
  const ReportDetailScreen({
    super.key,
    required this.language,
    required this.report,
    required this.onBackPressed,
    this.onDeletePressed,
    this.onUpdateReport,
  });

  final AppLanguage language;
  final ArchivedReport report;
  final VoidCallback onBackPressed;
  final VoidCallback? onDeletePressed;
  final ValueChanged<ArchivedReport>? onUpdateReport;

  @override
  State<ReportDetailScreen> createState() => _ReportDetailScreenState();
}

class _ReportDetailScreenState extends State<ReportDetailScreen> {
  bool _editMode = false;
  bool _exporting = false;

  late TextEditingController _titleCtrl;
  late TextEditingController _colorCtrl;
  late TextEditingController _mileageCtrl;
  late TextEditingController _plateCtrl;
  late TextEditingController _vinCtrl;
  late TextEditingController _yearCtrl;
  late TextEditingController _phoneCtrl;
  late TextEditingController _ownerCtrl;
  late TextEditingController _commentCtrl;

  @override
  void initState() {
    super.initState();
    _initControllers(widget.report);
  }

  @override
  void didUpdateWidget(covariant ReportDetailScreen oldWidget) {
    super.didUpdateWidget(oldWidget);
    if (oldWidget.report != widget.report && !_editMode) {
      _disposeControllers();
      _initControllers(widget.report);
    }
  }

  void _disposeControllers() {
    _titleCtrl.dispose();
    _colorCtrl.dispose();
    _mileageCtrl.dispose();
    _plateCtrl.dispose();
    _vinCtrl.dispose();
    _yearCtrl.dispose();
    _phoneCtrl.dispose();
    _ownerCtrl.dispose();
    _commentCtrl.dispose();
  }

  void _initControllers(ArchivedReport r) {
    _titleCtrl = TextEditingController(text: r.title);
    _colorCtrl = TextEditingController(text: r.metadata.color ?? '');
    _mileageCtrl = TextEditingController(text: r.metadata.mileage ?? '');
    _plateCtrl = TextEditingController(text: r.metadata.plate ?? '');
    _vinCtrl = TextEditingController(text: r.metadata.vin ?? '');
    _yearCtrl = TextEditingController(text: r.metadata.year ?? '');
    _phoneCtrl = TextEditingController(text: r.metadata.ownerPhone ?? '');
    _ownerCtrl = TextEditingController(text: r.metadata.ownerName ?? '');
    _commentCtrl = TextEditingController(text: r.metadata.comment ?? '');
  }

  @override
  void dispose() {
    _disposeControllers();
    super.dispose();
  }

  // ─── Helpers ─────────────────────────────────────────────────────────────

  bool get _isEnglish => widget.language == AppLanguage.english;
  AppStrings get _s => AppStrings.of(widget.language);

  void _showMessage(String message) {
    if (!mounted) {
      return;
    }
    ScaffoldMessenger.of(
      context,
    ).showSnackBar(SnackBar(content: Text(message)));
  }

  void _enterEditMode() => setState(() => _editMode = true);

  void _cancelEdit() {
    _initControllers(widget.report);
    setState(() => _editMode = false);
  }

  void _saveEdit() {
    final ArchivedReport updated = widget.report.copyWith(
      title: _titleCtrl.text.trim().isEmpty
          ? widget.report.title
          : _titleCtrl.text.trim(),
      metadata: widget.report.metadata.copyWith(
        color: _colorCtrl.text.trim(),
        mileage: _mileageCtrl.text.trim(),
        plate: _plateCtrl.text.trim(),
        vin: _vinCtrl.text.trim(),
        year: _yearCtrl.text.trim(),
        ownerPhone: _phoneCtrl.text.trim(),
        ownerName: _ownerCtrl.text.trim(),
        comment: _commentCtrl.text.trim(),
      ),
    );
    widget.onUpdateReport?.call(updated);
    setState(() => _editMode = false);
  }

  Future<void> _exportTxt() async {
    setState(() => _exporting = true);
    try {
      await ReportExportService.exportTxt(widget.report, widget.language);
      _showMessage(
        _isEnglish ? 'TXT export dialog opened' : 'Диалог экспорта TXT открыт',
      );
    } catch (error) {
      _showMessage(
        _isEnglish
            ? 'Failed to export TXT: $error'
            : 'Не удалось экспортировать TXT: $error',
      );
    } finally {
      if (mounted) setState(() => _exporting = false);
    }
  }

  Future<void> _exportPdf() async {
    setState(() => _exporting = true);
    try {
      await ReportExportService.exportPdf(widget.report, widget.language);
      _showMessage(
        _isEnglish
            ? 'PDF export dialog opened'
            : '\u0414\u0438\u0430\u043b\u043e\u0433 \u044d\u043a\u0441\u043f\u043e\u0440\u0442\u0430 PDF \u043e\u0442\u043a\u0440\u044b\u0442',
      );
    } catch (error) {
      _showMessage(
        _isEnglish
            ? 'Failed to export PDF: $error'
            : '\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u044d\u043a\u0441\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c PDF: $error',
      );
    } finally {
      if (mounted) setState(() => _exporting = false);
    }
  }

  void _confirmDelete() {
    showDialog<void>(
      context: context,
      builder: (BuildContext ctx) => AlertDialog(
        title: Text(_s.reportDeleteAction),
        content: Text('${_s.reportDeleteConfirm}\n${_s.reportDeleteHint}'),
        actions: <Widget>[
          TextButton(
            onPressed: () => Navigator.pop(ctx),
            child: Text(_s.cancel),
          ),
          ElevatedButton(
            style: ElevatedButton.styleFrom(
              backgroundColor: Colors.red,
              foregroundColor: Colors.white,
            ),
            onPressed: () {
              Navigator.pop(ctx);
              widget.onDeletePressed?.call();
            },
            child: Text(_isEnglish ? 'Delete' : 'Удалить'),
          ),
        ],
      ),
    );
  }

  // ─── Build ────────────────────────────────────────────────────────────────

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);
    final bool isDark = theme.brightness == Brightness.dark;

    return SafeArea(
      bottom: false,
      child: ColoredBox(
        color: theme.colorScheme.surface,
        child: Column(
          children: <Widget>[
            _buildHeader(theme),
            if (_exporting)
              LinearProgressIndicator(
                minHeight: 2,
                color: theme.colorScheme.primary,
              ),
            Expanded(
              child: ListView(
                padding: const EdgeInsets.fromLTRB(12, 0, 12, 24),
                children: <Widget>[
                  if (_editMode)
                    _buildEditableContent(isDark, theme)
                  else
                    _buildReadOnlyContent(isDark, theme),
                ],
              ),
            ),
          ],
        ),
      ),
    );
  }

  Widget _buildHeader(ThemeData theme) {
    return Padding(
      padding: const EdgeInsets.fromLTRB(4, 12, 4, 8),
      child: Row(
        children: <Widget>[
          IconButton(
            onPressed: _editMode ? _cancelEdit : widget.onBackPressed,
            icon: const Icon(Icons.arrow_back_ios_new),
          ),
          Expanded(
            child: Text(
              _editMode
                  ? _s.reportEditMeta
                  : (_isEnglish ? 'Report card' : 'Карточка отчета'),
              textAlign: TextAlign.center,
              style: TextStyle(
                color: theme.colorScheme.onSurface,
                fontSize: 17,
                fontWeight: FontWeight.w800,
              ),
            ),
          ),
          if (_editMode)
            IconButton(
              onPressed: _saveEdit,
              icon: Icon(Icons.check, color: theme.colorScheme.primary),
              tooltip: _s.save,
            )
          else ...<Widget>[
            IconButton(
              onPressed: _enterEditMode,
              icon: const Icon(Icons.edit_outlined),
              tooltip: _s.reportEditMeta,
            ),
            PopupMenuButton<_MenuAction>(
              icon: const Icon(Icons.more_vert),
              onSelected: (_MenuAction action) {
                switch (action) {
                  case _MenuAction.txt:
                    unawaited(_exportTxt());
                  case _MenuAction.pdf:
                    unawaited(_exportPdf());
                  case _MenuAction.delete:
                    _confirmDelete();
                }
              },
              itemBuilder: (BuildContext ctx) => <PopupMenuEntry<_MenuAction>>[
                PopupMenuItem<_MenuAction>(
                  value: _MenuAction.txt,
                  child: ListTile(
                    leading: const Icon(Icons.text_snippet_outlined),
                    title: Text(_s.reportExportTxt),
                    dense: true,
                    contentPadding: EdgeInsets.zero,
                  ),
                ),
                PopupMenuItem<_MenuAction>(
                  value: _MenuAction.pdf,
                  child: ListTile(
                    leading: const Icon(Icons.picture_as_pdf_outlined),
                    title: Text(_s.reportExportPdf),
                    dense: true,
                    contentPadding: EdgeInsets.zero,
                  ),
                ),
                const PopupMenuDivider(),
                PopupMenuItem<_MenuAction>(
                  value: _MenuAction.delete,
                  child: ListTile(
                    leading: const Icon(
                      Icons.delete_outline,
                      color: Colors.red,
                    ),
                    title: Text(
                      _s.reportDeleteAction,
                      style: const TextStyle(color: Colors.red),
                    ),
                    dense: true,
                    contentPadding: EdgeInsets.zero,
                  ),
                ),
              ],
            ),
          ],
        ],
      ),
    );
  }

  // ─── Read-only view ───────────────────────────────────────────────────────

  Widget _buildReadOnlyContent(bool isDark, ThemeData theme) {
    final Map<String, List<ReportMeasurementRecord>> grouped =
        <String, List<ReportMeasurementRecord>>{};
    for (final ReportMeasurementRecord item in widget.report.measurements) {
      grouped
          .putIfAbsent(item.partLabel, () => <ReportMeasurementRecord>[])
          .add(item);
    }

    final Color borderColor = isDark
        ? const Color(0xFF2D3640)
        : const Color(0xFFE1E6EF);
    final Color cardColor = isDark ? const Color(0xFF1B2027) : Colors.white;

    return Column(
      crossAxisAlignment: CrossAxisAlignment.start,
      children: <Widget>[
        if ((widget.report.companyLogoPath?.isNotEmpty ?? false) ||
            (widget.report.expertPhotoPath?.isNotEmpty ?? false)) ...<Widget>[
          _ReportMediaRow(
            isDark: isDark,
            companyLogoPath: widget.report.companyLogoPath,
            expertPhotoPath: widget.report.expertPhotoPath,
            companyLabel: _isEnglish ? 'Logo' : 'Логотип',
            expertLabel: _isEnglish ? 'Expert photo' : 'Фото эксперта',
          ),
          const SizedBox(height: 12),
        ],
        // ── General info ──
        _InfoCard(
          isDark: isDark,
          title: widget.report.title,
          lines: <String>[
            '${_isEnglish ? "Vehicle" : "Автомобиль"}: '
                '${widget.report.brand} ${widget.report.model} • ${widget.report.carBody}',
            '${_isEnglish ? "Company" : "Компания"}: ${widget.report.company}',
            '${_isEnglish ? "Expert" : "Эксперт"}: ${widget.report.expert}',
            '${_isEnglish ? "Device" : "Устройство"}: '
                '${widget.report.metadata.deviceName ?? "--"} / '
                '${widget.report.metadata.deviceSerial ?? "--"}',
          ],
        ),
        const SizedBox(height: 12),

        // ── Owner / car metadata ──
        _InfoCard(
          isDark: isDark,
          title: _isEnglish ? 'Owner' : 'Владелец',
          lines: <String>[
            '${_isEnglish ? "Owner" : "Владелец"}: ${widget.report.metadata.ownerName ?? "--"}',
            '${_isEnglish ? "Phone" : "Телефон"}: ${widget.report.metadata.ownerPhone ?? "--"}',
            '${_isEnglish ? "Plate" : "Гос. номер"}: ${widget.report.metadata.plate ?? "--"}',
            'VIN: ${widget.report.metadata.vin ?? "--"}',
            '${_isEnglish ? "Year" : "Год"}: ${widget.report.metadata.year ?? "--"}',
            '${_isEnglish ? "Color" : "Цвет"}: ${widget.report.metadata.color ?? "--"}',
            '${_isEnglish ? "Mileage" : "Пробег"}: ${widget.report.metadata.mileage ?? "--"}',
          ],
        ),
        const SizedBox(height: 12),

        // ── Comment ──
        _InfoCard(
          isDark: isDark,
          title: _isEnglish ? 'Comment' : 'Комментарий',
          lines: <String>[widget.report.metadata.comment ?? '--'],
        ),
        const SizedBox(height: 12),

        // ── Measurements ──
        Text(
          _isEnglish ? 'Measurements by part' : 'Замеры по элементам',
          style: const TextStyle(fontSize: 16, fontWeight: FontWeight.w800),
        ),
        const SizedBox(height: 8),
        ...grouped.entries.map((
          MapEntry<String, List<ReportMeasurementRecord>> entry,
        ) {
          return Padding(
            padding: const EdgeInsets.only(bottom: 10),
            child: _MeasurementsByPartCard(
              isDark: isDark,
              borderColor: borderColor,
              cardColor: cardColor,
              partName: entry.key,
              records: entry.value,
            ),
          );
        }),
      ],
    );
  }

  // ─── Edit view ────────────────────────────────────────────────────────────

  Widget _buildEditableContent(bool isDark, ThemeData theme) {
    return Column(
      crossAxisAlignment: CrossAxisAlignment.start,
      children: <Widget>[
        _EditSection(
          isDark: isDark,
          children: <Widget>[
            _EditField(label: _s.reportNameField, controller: _titleCtrl),
          ],
        ),
        const SizedBox(height: 12),
        _EditSection(
          isDark: isDark,
          children: <Widget>[
            _EditField(label: _s.reportColorField, controller: _colorCtrl),
            _EditField(
              label: _s.reportMileageField,
              controller: _mileageCtrl,
              keyboardType: TextInputType.number,
            ),
            _EditField(
              label: _s.reportPlateField,
              controller: _plateCtrl,
              textCapitalization: TextCapitalization.characters,
            ),
            _EditField(
              label: 'VIN',
              controller: _vinCtrl,
              textCapitalization: TextCapitalization.characters,
            ),
            _EditField(
              label: _s.reportYearField,
              controller: _yearCtrl,
              keyboardType: TextInputType.number,
            ),
          ],
        ),
        const SizedBox(height: 12),
        _EditSection(
          isDark: isDark,
          children: <Widget>[
            _EditField(
              label: _s.reportPhoneField,
              controller: _phoneCtrl,
              keyboardType: TextInputType.phone,
            ),
            _EditField(
              label: _s.reportOwnerField,
              controller: _ownerCtrl,
              textCapitalization: TextCapitalization.words,
            ),
          ],
        ),
        const SizedBox(height: 12),
        _EditSection(
          isDark: isDark,
          children: <Widget>[
            _EditField(
              label: _s.reportCommentField,
              controller: _commentCtrl,
              maxLines: 4,
              textCapitalization: TextCapitalization.sentences,
            ),
          ],
        ),
        const SizedBox(height: 20),
        SizedBox(
          width: double.infinity,
          height: 54,
          child: ElevatedButton(
            onPressed: _saveEdit,
            child: Text(
              _s.save,
              style: const TextStyle(fontSize: 16, fontWeight: FontWeight.w700),
            ),
          ),
        ),
        const SizedBox(height: 10),
        SizedBox(
          width: double.infinity,
          height: 54,
          child: OutlinedButton(
            onPressed: _cancelEdit,
            child: Text(
              _s.cancel,
              style: const TextStyle(fontSize: 16, fontWeight: FontWeight.w700),
            ),
          ),
        ),
      ],
    );
  }
}

// ─── Menu action enum ─────────────────────────────────────────────────────────

enum _MenuAction { txt, pdf, delete }

// ─── Shared UI components ─────────────────────────────────────────────────────

class _ReportMediaRow extends StatelessWidget {
  const _ReportMediaRow({
    required this.isDark,
    required this.companyLogoPath,
    required this.expertPhotoPath,
    required this.companyLabel,
    required this.expertLabel,
  });

  final bool isDark;
  final String? companyLogoPath;
  final String? expertPhotoPath;
  final String companyLabel;
  final String expertLabel;

  @override
  Widget build(BuildContext context) {
    return Row(
      children: <Widget>[
        Expanded(
          child: _ReportMediaPreview(
            label: companyLabel,
            imagePath: companyLogoPath,
            isDark: isDark,
          ),
        ),
        const SizedBox(width: 12),
        Expanded(
          child: _ReportMediaPreview(
            label: expertLabel,
            imagePath: expertPhotoPath,
            isDark: isDark,
          ),
        ),
      ],
    );
  }
}

class _ReportMediaPreview extends StatelessWidget {
  const _ReportMediaPreview({
    required this.label,
    required this.imagePath,
    required this.isDark,
  });

  final String label;
  final String? imagePath;
  final bool isDark;

  @override
  Widget build(BuildContext context) {
    final Color borderColor = isDark
        ? const Color(0xFF2D3640)
        : const Color(0xFFE1E6EF);
    final Color cardColor = isDark ? const Color(0xFF1B2027) : Colors.white;
    final Color mutedColor =
        isDark ? const Color(0xFF96A0AD) : const Color(0xFF6B7280);
    final String? path = imagePath?.trim();
    final File? imageFile = path == null || path.isEmpty ? null : File(path);

    return Container(
      padding: const EdgeInsets.all(12),
      decoration: BoxDecoration(
        color: cardColor,
        border: Border.all(color: borderColor),
        borderRadius: BorderRadius.circular(14),
      ),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: <Widget>[
          Text(label, style: TextStyle(color: mutedColor)),
          const SizedBox(height: 8),
          ClipRRect(
            borderRadius: BorderRadius.circular(10),
            child: SizedBox(
              height: 96,
              width: double.infinity,
              child: imageFile != null && imageFile.existsSync()
                  ? Image.file(imageFile, fit: BoxFit.cover)
                  : ColoredBox(
                      color: mutedColor.withValues(alpha: 0.12),
                      child: Icon(Icons.image_outlined, color: mutedColor),
                    ),
            ),
          ),
        ],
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
    final Color borderColor = isDark
        ? const Color(0xFF2D3640)
        : const Color(0xFFE1E6EF);
    final Color cardColor = isDark ? const Color(0xFF1B2027) : Colors.white;
    final Color secondary = isDark
        ? const Color(0xFF96A0AD)
        : const Color(0xFF6B7280);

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
                style: TextStyle(color: secondary, fontWeight: FontWeight.w600),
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
    required this.borderColor,
    required this.cardColor,
    required this.partName,
    required this.records,
  });

  final bool isDark;
  final Color borderColor;
  final Color cardColor;
  final String partName;
  final List<ReportMeasurementRecord> records;

  @override
  Widget build(BuildContext context) {
    final Color secondary = isDark
        ? const Color(0xFF96A0AD)
        : const Color(0xFF6B7280);
    final List<ReportMeasurementRecord> sorted =
        List<ReportMeasurementRecord>.from(records)..sort(
          (ReportMeasurementRecord a, ReportMeasurementRecord b) =>
              a.pointNumber.compareTo(b.pointNumber),
        );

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
              padding: const EdgeInsets.only(bottom: 10),
              child: Row(
                crossAxisAlignment: CrossAxisAlignment.start,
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
                          '${item.valueMicrons} мкм  •  ${item.metalType}',
                          style: const TextStyle(fontWeight: FontWeight.w700),
                        ),
                        Text(
                          item.statusMessage,
                          style: TextStyle(
                            color: secondary,
                            fontWeight: FontWeight.w600,
                            fontSize: 12,
                          ),
                        ),
                        if (item.note.isNotEmpty)
                          Padding(
                            padding: const EdgeInsets.only(top: 3),
                            child: Text(
                              item.note,
                              style: TextStyle(
                                color: secondary,
                                fontSize: 12,
                                fontStyle: FontStyle.italic,
                              ),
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

// ─── Edit helpers ─────────────────────────────────────────────────────────────

class _EditSection extends StatelessWidget {
  const _EditSection({required this.isDark, required this.children});

  final bool isDark;
  final List<Widget> children;

  @override
  Widget build(BuildContext context) {
    final Color borderColor = isDark
        ? const Color(0xFF2D3640)
        : const Color(0xFFE1E6EF);
    final Color cardColor = isDark ? const Color(0xFF1B2027) : Colors.white;

    return Container(
      padding: const EdgeInsets.fromLTRB(14, 10, 14, 6),
      decoration: BoxDecoration(
        color: cardColor,
        borderRadius: BorderRadius.circular(16),
        border: Border.all(color: borderColor),
      ),
      child: Column(
        children: children
            .map(
              (Widget child) => Padding(
                padding: const EdgeInsets.only(bottom: 8),
                child: child,
              ),
            )
            .toList(),
      ),
    );
  }
}

class _EditField extends StatelessWidget {
  const _EditField({
    required this.label,
    required this.controller,
    this.keyboardType,
    this.maxLines = 1,
    this.textCapitalization = TextCapitalization.none,
  });

  final String label;
  final TextEditingController controller;
  final TextInputType? keyboardType;
  final int maxLines;
  final TextCapitalization textCapitalization;

  @override
  Widget build(BuildContext context) {
    return TextField(
      controller: controller,
      keyboardType: keyboardType,
      maxLines: maxLines,
      textCapitalization: textCapitalization,
      decoration: InputDecoration(
        labelText: label,
        border: const OutlineInputBorder(),
        contentPadding: const EdgeInsets.symmetric(
          horizontal: 12,
          vertical: 10,
        ),
        isDense: true,
      ),
    );
  }
}

Color _colorFromHex(String colorHex) {
  final String normalized = colorHex.replaceAll('#', '');
  final String value = normalized.length == 6 ? 'FF$normalized' : normalized;
  return Color(int.parse(value, radix: 16));
}
