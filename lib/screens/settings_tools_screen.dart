import 'dart:async';

import 'dart:io';

import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

import '../app_settings.dart';
import '../models/app_models.dart';
import '../services/thickness_gauge_service.dart';

String _l(AppLanguage language, String ru, String en) {
  return language == AppLanguage.english ? en : ru;
}

class ReportSettingsEditResult {
  const ReportSettingsEditResult({
    required this.brands,
    required this.companies,
    required this.experts,
    required this.resetSelections,
  });

  final List<ReportBrand> brands;
  final List<NamedOption> companies;
  final List<NamedOption> experts;
  final bool resetSelections;
}

class ReportSettingsToolsScreen extends StatefulWidget {
  const ReportSettingsToolsScreen({
    super.key,
    required this.language,
    required this.brands,
    required this.companies,
    required this.experts,
    required this.bodies,
    required this.bodyTemplates,
  });

  final AppLanguage language;
  final List<ReportBrand> brands;
  final List<NamedOption> companies;
  final List<NamedOption> experts;
  final List<CarBodyOption> bodies;
  final List<ReportBodyTemplate> bodyTemplates;

  @override
  State<ReportSettingsToolsScreen> createState() =>
      _ReportSettingsToolsScreenState();
}

class _ReportSettingsToolsScreenState extends State<ReportSettingsToolsScreen> {
  late List<ReportBrand> _brands;
  late List<NamedOption> _companies;
  late List<NamedOption> _experts;
  bool _resetSelections = false;

  @override
  void initState() {
    super.initState();
    _brands = widget.brands
        .map(
          (ReportBrand brand) => ReportBrand(
            name: brand.name,
            models: brand.models
                .map(
                  (ReportModel model) => ReportModel(
                    name: model.name,
                    defaultBodyId: model.defaultBodyId,
                  ),
                )
                .toList(growable: false),
          ),
        )
        .toList(growable: true);
    _companies = widget.companies
        .map(
          (NamedOption option) => NamedOption(
            option.name,
            imagePath: option.imagePath,
          ),
        )
        .toList(growable: true);
    _experts = widget.experts
        .map(
          (NamedOption option) => NamedOption(
            option.name,
            imagePath: option.imagePath,
          ),
        )
        .toList(growable: true);
  }

  Future<void> _addBrand() async {
    final String? name = await _showTextInputDialog(
      context,
      title: _l(widget.language, 'Новая марка', 'New brand'),
      label: _l(widget.language, 'Название марки', 'Brand name'),
    );
    if (name == null || _brands.any((ReportBrand item) => item.name == name)) {
      return;
    }
    setState(() {
      _brands.add(ReportBrand(name: name, models: const <ReportModel>[]));
    });
  }

  Future<void> _addModel(ReportBrand brand) async {
    final _ModelInputResult? result = await showDialog<_ModelInputResult>(
      context: context,
      builder: (BuildContext context) {
        return _ModelInputDialog(
          language: widget.language,
          bodies: widget.bodies,
        );
      },
    );
    if (result == null) {
      return;
    }
    final int brandIndex = _brands.indexWhere(
      (ReportBrand item) => item.name == brand.name,
    );
    if (brandIndex < 0) {
      return;
    }
    final List<ReportModel> updatedModels =
        List<ReportModel>.from(_brands[brandIndex].models);
    if (updatedModels.any((ReportModel item) => item.name == result.name)) {
      return;
    }
    updatedModels.add(
      ReportModel(name: result.name, defaultBodyId: result.defaultBodyId),
    );
    setState(() {
      _brands[brandIndex] =
          ReportBrand(name: _brands[brandIndex].name, models: updatedModels);
    });
  }

  void _removeBrand(ReportBrand brand) {
    setState(() {
      _brands.removeWhere((ReportBrand item) => item.name == brand.name);
      _resetSelections = true;
    });
  }

  void _removeModel(ReportBrand brand, ReportModel model) {
    final int brandIndex = _brands.indexWhere(
      (ReportBrand item) => item.name == brand.name,
    );
    if (brandIndex < 0) {
      return;
    }
    final List<ReportModel> updatedModels = _brands[brandIndex].models
        .where((ReportModel item) => item.name != model.name)
        .toList(growable: true);
    setState(() {
      _brands[brandIndex] =
          ReportBrand(name: _brands[brandIndex].name, models: updatedModels);
      _resetSelections = true;
    });
  }

  Future<void> _addNamedItem(
    List<NamedOption> items, {
    required String title,
    required String label,
  }) async {
    final String? value = await _showTextInputDialog(
      context,
      title: title,
      label: label,
    );
    if (value == null || items.any((NamedOption item) => item.name == value)) {
      return;
    }
    setState(() {
      items.add(NamedOption(value));
    });
  }

  void _removeNamedItem(List<NamedOption> items, NamedOption option) {
    setState(() {
      items.removeWhere((NamedOption item) => item.name == option.name);
      _resetSelections = true;
    });
  }

  void _updateNamedItemImagePath(
    List<NamedOption> items,
    NamedOption option,
    String? imagePath,
  ) {
    final int index = items.indexWhere(
      (NamedOption item) => item.name == option.name,
    );
    if (index < 0) {
      return;
    }
    setState(() {
      items[index] = items[index].copyWith(
        imagePath: imagePath,
        clearImagePath: imagePath == null,
      );
    });
  }

  void _saveAndClose() {
    Navigator.of(context).pop(
      ReportSettingsEditResult(
        brands: List<ReportBrand>.unmodifiable(_brands),
        companies: List<NamedOption>.unmodifiable(_companies),
        experts: List<NamedOption>.unmodifiable(_experts),
        resetSelections: _resetSelections,
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        centerTitle: true,
        leading: IconButton(
          onPressed: _saveAndClose,
          icon: const Icon(Icons.arrow_back),
        ),
        title: Text(_l(widget.language, 'Настройка отчетов', 'Report settings')),
      ),
      body: ListView(
        padding: const EdgeInsets.fromLTRB(8, 2, 8, 16),
        children: <Widget>[
          _ReportSettingsMenuSection(
            title: _l(widget.language, 'Настройка автомобилей', 'Vehicle setup'),
          ),
          _ReportSettingsMenuTile(
            title: _l(widget.language, 'Марки автомобилей', 'Vehicle brands'),
            onTap: () {
              Navigator.of(context).push(
                MaterialPageRoute<void>(
                  builder: (BuildContext context) => _ReportBrandsScreen(
                    language: widget.language,
                    brands: _brands,
                    bodies: widget.bodies,
                    onAddBrand: _addBrand,
                    onAddModel: _addModel,
                    onRemoveBrand: _removeBrand,
                    onRemoveModel: _removeModel,
                  ),
                ),
              );
            },
          ),
          _ReportSettingsMenuTile(
            title: _l(widget.language, 'Модели автомобилей', 'Vehicle models'),
            onTap: () {
              Navigator.of(context).push(
                MaterialPageRoute<void>(
                  builder: (BuildContext context) => _ReportModelsScreen(
                    language: widget.language,
                    brands: _brands,
                    bodies: widget.bodies,
                    onAddModel: _addModel,
                    onRemoveModel: _removeModel,
                  ),
                ),
              );
            },
          ),
          const SizedBox(height: 6),
          _ReportSettingsMenuSection(
            title: _l(widget.language, 'Настройки экспертов', 'Expert settings'),
          ),
          _ReportSettingsMenuTile(
            title: _l(widget.language, 'Компании', 'Companies'),
            onTap: () {
              Navigator.of(context).push(
                MaterialPageRoute<void>(
                  builder: (BuildContext context) => _NamedOptionsScreen(
                    language: widget.language,
                    title: _l(widget.language, 'Компании', 'Companies'),
                    imageLabel: _l(widget.language, 'Логотип', 'Logo'),
                    items: _companies,
                    emptyLabel: _l(
                      widget.language,
                      'Компаний пока нет',
                      'No companies yet',
                    ),
                    onAdd: () => _addNamedItem(
                      _companies,
                      title: _l(widget.language, 'Новая компания', 'New company'),
                      label: _l(
                        widget.language,
                        'Название компании',
                        'Company name',
                      ),
                    ),
                    onRemove: (NamedOption item) =>
                        _removeNamedItem(_companies, item),
                    onImagePathChanged: (NamedOption item, String? path) =>
                        _updateNamedItemImagePath(_companies, item, path),
                  ),
                ),
              );
            },
          ),
          _ReportSettingsMenuTile(
            title: _l(widget.language, 'Эксперты', 'Experts'),
            onTap: () {
              Navigator.of(context).push(
                MaterialPageRoute<void>(
                  builder: (BuildContext context) => _NamedOptionsScreen(
                    language: widget.language,
                    title: _l(widget.language, 'Эксперты', 'Experts'),
                    imageLabel: _l(widget.language, 'Фото эксперта', 'Expert photo'),
                    items: _experts,
                    emptyLabel: _l(
                      widget.language,
                      'Экспертов пока нет',
                      'No experts yet',
                    ),
                    onAdd: () => _addNamedItem(
                      _experts,
                      title: _l(widget.language, 'Новый эксперт', 'New expert'),
                      label: _l(widget.language, 'Имя эксперта', 'Expert name'),
                    ),
                    onRemove: (NamedOption item) =>
                        _removeNamedItem(_experts, item),
                    onImagePathChanged: (NamedOption item, String? path) =>
                        _updateNamedItemImagePath(_experts, item, path),
                  ),
                ),
              );
            },
          ),
          _ReportSettingsMenuTile(
            title: _l(widget.language, 'Точки измерения', 'Measurement points'),
            onTap: () {
              Navigator.of(context).push(
                MaterialPageRoute<void>(
                  builder: (BuildContext context) =>
                      MeasurementPointsPreviewScreen(
                    language: widget.language,
                    bodies: widget.bodies,
                    bodyTemplates: widget.bodyTemplates,
                  ),
                ),
              );
            },
          ),
        ],
      ),
    );
  }
}

class _ReportSettingsMenuSection extends StatelessWidget {
  const _ReportSettingsMenuSection({required this.title});

  final String title;

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);
    return Padding(
      padding: const EdgeInsets.only(bottom: 4),
      child: Text(
        title,
        textAlign: TextAlign.center,
        style: theme.textTheme.titleMedium?.copyWith(
          color: theme.colorScheme.onSurface.withValues(alpha: 0.72),
          fontSize: 14,
          fontWeight: FontWeight.w400,
        ),
      ),
    );
  }
}

class _ReportSettingsMenuTile extends StatelessWidget {
  const _ReportSettingsMenuTile({
    required this.title,
    required this.onTap,
  });

  final String title;
  final VoidCallback onTap;

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);
    final Color borderColor = theme.colorScheme.onSurface.withValues(
      alpha: theme.brightness == Brightness.dark ? 0.88 : 0.28,
    );
    final Color textColor = theme.colorScheme.onSurface.withValues(alpha: 0.78);

    return Padding(
      padding: const EdgeInsets.only(bottom: 5),
      child: Material(
        color: Colors.transparent,
        child: InkWell(
          onTap: onTap,
          borderRadius: BorderRadius.circular(8),
          child: Container(
            constraints: const BoxConstraints(minHeight: 57),
            padding: const EdgeInsets.symmetric(horizontal: 12),
            decoration: BoxDecoration(
              borderRadius: BorderRadius.circular(8),
              border: Border.all(color: borderColor, width: 1),
            ),
            child: Row(
              children: <Widget>[
                Expanded(
                  child: Text(
                    title,
                    style: theme.textTheme.titleLarge?.copyWith(
                      color: textColor,
                      fontSize: 14,
                      fontWeight: FontWeight.w400,
                    ),
                  ),
                ),
                Icon(
                  Icons.chevron_right,
                  color: textColor,
                  size: 20,
                ),
              ],
            ),
          ),
        ),
      ),
    );
  }
}

class _ReportBrandsScreen extends StatefulWidget {
  const _ReportBrandsScreen({
    required this.language,
    required this.brands,
    required this.bodies,
    required this.onAddBrand,
    required this.onAddModel,
    required this.onRemoveBrand,
    required this.onRemoveModel,
  });

  final AppLanguage language;
  final List<ReportBrand> brands;
  final List<CarBodyOption> bodies;
  final Future<void> Function() onAddBrand;
  final Future<void> Function(ReportBrand brand) onAddModel;
  final ValueChanged<ReportBrand> onRemoveBrand;
  final void Function(ReportBrand brand, ReportModel model) onRemoveModel;

  @override
  State<_ReportBrandsScreen> createState() => _ReportBrandsScreenState();
}

class _ReportBrandsScreenState extends State<_ReportBrandsScreen> {
  Future<void> _addBrand() async {
    await widget.onAddBrand();
    if (mounted) {
      setState(() {});
    }
  }

  Future<void> _addModel(ReportBrand brand) async {
    await widget.onAddModel(brand);
    if (mounted) {
      setState(() {});
    }
  }

  void _removeBrand(ReportBrand brand) {
    widget.onRemoveBrand(brand);
    setState(() {});
  }

  void _removeModel(ReportBrand brand, ReportModel model) {
    widget.onRemoveModel(brand, model);
    setState(() {});
  }

  @override
  Widget build(BuildContext context) {
    final Map<String, String> bodyNames = <String, String>{
      for (final CarBodyOption body in widget.bodies) body.id: body.name,
    };

    return Scaffold(
      appBar: AppBar(
        title: Text(_l(widget.language, 'Марки автомобилей', 'Vehicle brands')),
        actions: <Widget>[
          IconButton(
            onPressed: _addBrand,
            icon: const Icon(Icons.add),
          ),
        ],
      ),
      body: ListView(
        padding: const EdgeInsets.all(16),
        children: <Widget>[
          for (final ReportBrand brand in widget.brands)
            _BrandCard(
              language: widget.language,
              brand: brand,
              bodyNames: bodyNames,
              onAddModel: () => _addModel(brand),
              onRemoveBrand: () => _removeBrand(brand),
              onRemoveModel: (ReportModel model) => _removeModel(brand, model),
            ),
          if (widget.brands.isEmpty)
            _EmptySettingsCard(
              text: _l(widget.language, 'Марок пока нет', 'No brands yet'),
            ),
        ],
      ),
    );
  }
}

class _ReportModelsScreen extends StatefulWidget {
  const _ReportModelsScreen({
    required this.language,
    required this.brands,
    required this.bodies,
    required this.onAddModel,
    required this.onRemoveModel,
  });

  final AppLanguage language;
  final List<ReportBrand> brands;
  final List<CarBodyOption> bodies;
  final Future<void> Function(ReportBrand brand) onAddModel;
  final void Function(ReportBrand brand, ReportModel model) onRemoveModel;

  @override
  State<_ReportModelsScreen> createState() => _ReportModelsScreenState();
}

class _ReportModelsScreenState extends State<_ReportModelsScreen> {
  Future<void> _addModel(ReportBrand brand) async {
    await widget.onAddModel(brand);
    if (mounted) {
      setState(() {});
    }
  }

  void _removeModel(ReportBrand brand, ReportModel model) {
    widget.onRemoveModel(brand, model);
    setState(() {});
  }

  @override
  Widget build(BuildContext context) {
    final Map<String, String> bodyNames = <String, String>{
      for (final CarBodyOption body in widget.bodies) body.id: body.name,
    };

    return Scaffold(
      appBar: AppBar(
        title: Text(_l(widget.language, 'Модели автомобилей', 'Vehicle models')),
      ),
      body: ListView(
        padding: const EdgeInsets.all(16),
        children: <Widget>[
          for (final ReportBrand brand in widget.brands)
            Card(
              margin: const EdgeInsets.only(bottom: 12),
              child: ExpansionTile(
                title: Text(brand.name),
                subtitle: Text(
                  _l(
                    widget.language,
                    'Моделей: ${brand.models.length}',
                    'Models: ${brand.models.length}',
                  ),
                ),
                childrenPadding: const EdgeInsets.fromLTRB(16, 0, 16, 16),
                children: <Widget>[
                  for (final ReportModel model in brand.models)
                    ListTile(
                      contentPadding: EdgeInsets.zero,
                      title: Text(model.name),
                      subtitle:
                          Text(bodyNames[model.defaultBodyId] ?? model.defaultBodyId),
                      trailing: IconButton(
                        onPressed: () => _removeModel(brand, model),
                        icon: const Icon(Icons.delete_outline),
                      ),
                    ),
                  Align(
                    alignment: Alignment.centerLeft,
                    child: OutlinedButton.icon(
                      onPressed: () => _addModel(brand),
                      icon: const Icon(Icons.add),
                      label: Text(
                        _l(widget.language, 'Добавить модель', 'Add model'),
                      ),
                    ),
                  ),
                ],
              ),
            ),
          if (widget.brands.isEmpty)
            _EmptySettingsCard(
              text: _l(
                widget.language,
                'Сначала добавьте марку автомобиля',
                'Add a vehicle brand first',
              ),
            ),
        ],
      ),
    );
  }
}

class _NamedOptionsScreen extends StatefulWidget {
  const _NamedOptionsScreen({
    required this.language,
    required this.title,
    required this.imageLabel,
    required this.items,
    required this.emptyLabel,
    required this.onAdd,
    required this.onRemove,
    required this.onImagePathChanged,
  });

  final AppLanguage language;
  final String title;
  final String imageLabel;
  final List<NamedOption> items;
  final String emptyLabel;
  final Future<void> Function() onAdd;
  final ValueChanged<NamedOption> onRemove;
  final void Function(NamedOption item, String? imagePath) onImagePathChanged;

  @override
  State<_NamedOptionsScreen> createState() => _NamedOptionsScreenState();
}

class _NamedOptionsScreenState extends State<_NamedOptionsScreen> {
  Future<void> _add() async {
    await widget.onAdd();
    if (mounted) {
      setState(() {});
    }
  }

  void _remove(NamedOption item) {
    widget.onRemove(item);
    setState(() {});
  }

  Future<void> _editImagePath(NamedOption item) async {
    if (item.imagePath != null && item.imagePath!.isNotEmpty) {
      final bool? shouldRemove = await showDialog<bool>(
        context: context,
        builder: (BuildContext context) {
          return AlertDialog(
            title: Text(widget.imageLabel),
            actions: <Widget>[
              TextButton(
                onPressed: () => Navigator.of(context).pop(false),
                child: Text(_l(widget.language, 'Выбрать из галереи', 'Choose from gallery')),
              ),
              TextButton(
                onPressed: () => Navigator.of(context).pop(true),
                child: Text(_l(widget.language, 'Удалить фото', 'Remove photo')),
              ),
            ],
          );
        },
      );
      if (shouldRemove == null) {
        return;
      }
      if (shouldRemove) {
        widget.onImagePathChanged(item, null);
        if (mounted) {
          setState(() {});
        }
        return;
      }
    }

    final String? path = await ThicknessGaugeService.pickImageFromGallery();
    if (path == null || path.isEmpty) {
      return;
    }
    widget.onImagePathChanged(item, path);
    if (mounted) {
      setState(() {});
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text(widget.title),
        actions: <Widget>[
          IconButton(
            onPressed: _add,
            icon: const Icon(Icons.add),
          ),
        ],
      ),
      body: ListView(
        padding: const EdgeInsets.all(16),
        children: <Widget>[
          _NamedOptionCardList(
            language: widget.language,
            imageLabel: widget.imageLabel,
            items: widget.items,
            emptyLabel: widget.emptyLabel,
            onRemove: _remove,
            onEditImagePath: _editImagePath,
          ),
        ],
      ),
    );
  }
}

class _EmptySettingsCard extends StatelessWidget {
  const _EmptySettingsCard({required this.text});

  final String text;

  @override
  Widget build(BuildContext context) {
    return Card(
      child: Padding(
        padding: const EdgeInsets.all(16),
        child: Text(text),
      ),
    );
  }
}

class MeasurementPointsPreviewScreen extends StatelessWidget {
  const MeasurementPointsPreviewScreen({
    super.key,
    required this.language,
    required this.bodies,
    required this.bodyTemplates,
  });

  final AppLanguage language;
  final List<CarBodyOption> bodies;
  final List<ReportBodyTemplate> bodyTemplates;

  @override
  Widget build(BuildContext context) {
    final Map<String, String> bodyNames = <String, String>{
      for (final CarBodyOption body in bodies) body.id: body.name,
    };
    return Scaffold(
      appBar: AppBar(
        title: Text(_l(language, 'Точки замера', 'Measurement points')),
      ),
      body: ListView(
        padding: const EdgeInsets.all(16),
        children: bodyTemplates.map((ReportBodyTemplate template) {
          return Card(
            child: ExpansionTile(
              title: Text(bodyNames[template.bodyId] ?? template.label),
              subtitle: Text(
                _l(
                  language,
                  'Деталей: ${template.parts.length}',
                  'Parts: ${template.parts.length}',
                ),
              ),
              children: template.parts.map((ReportPartTemplate part) {
                return ListTile(
                  title: Text(part.label),
                  trailing: Text('${part.points.length}'),
                );
              }).toList(growable: false),
            ),
          );
        }).toList(growable: false),
      ),
    );
  }
}

class MeasurementRulesScreen extends StatelessWidget {
  const MeasurementRulesScreen({
    super.key,
    required this.language,
  });

  final AppLanguage language;

  @override
  Widget build(BuildContext context) {
    final List<String> rules = <String>[
      _l(
        language,
        'Сравнивайте симметричные элементы кузова: левое и правое крыло, двери, стойки.',
        'Compare symmetrical body parts: left/right fenders, doors and pillars.',
      ),
      _l(
        language,
        'Крыша обычно служит эталоном: чаще всего она остается в заводском окрасе.',
        'The roof is usually the reference point because it often keeps the factory paint.',
      ),
      _l(
        language,
        'Для заводского ЛКП типичный диапазон около 80-180 мкм, но важнее равномерность по кузову.',
        'Factory paint is often around 80-180 microns, but uniformity across the body matters more.',
      ),
      _l(
        language,
        'Повышенные значения и большой разброс между соседними точками указывают на перекрас или ремонт.',
        'Higher readings and large spread between nearby points indicate repainting or repair.',
      ),
      _l(
        language,
        'Значения 300+ мкм часто означают шпаклевку, а 1000+ мкм уже говорят о серьезном ремонте.',
        'Values above 300 microns often suggest filler, while 1000+ microns usually means heavy repair.',
      ),
    ];
    return Scaffold(
      appBar: AppBar(
        title: Text(_l(language, 'Правила измерения', 'Measurement rules')),
      ),
      body: ListView.separated(
        padding: const EdgeInsets.all(16),
        itemBuilder: (BuildContext context, int index) {
          return Card(
            child: Padding(
              padding: const EdgeInsets.all(16),
              child: Text(
                '${index + 1}. ${rules[index]}',
                style: const TextStyle(fontSize: 15, height: 1.4),
              ),
            ),
          );
        },
        separatorBuilder: (_, _) => const SizedBox(height: 10),
        itemCount: rules.length,
      ),
    );
  }
}

enum DetectorKind {
  galvanized,
  magneticPutty,
}

class DetectorSettingsScreen extends StatefulWidget {
  const DetectorSettingsScreen({
    super.key,
    required this.language,
    required this.service,
    required this.kind,
  });

  final AppLanguage language;
  final ThicknessGaugeService service;
  final DetectorKind kind;

  @override
  State<DetectorSettingsScreen> createState() => _DetectorSettingsScreenState();
}

class _DetectorSettingsScreenState extends State<DetectorSettingsScreen> {
  DeviceDetectorSnapshot? _snapshot;
  bool _loading = true;
  int? _currentValue;

  @override
  void initState() {
    super.initState();
    unawaited(_load());
  }

  Future<void> _load() async {
    setState(() {
      _loading = true;
    });
    final DeviceDetectorSnapshot snapshot = widget.kind == DetectorKind.galvanized
        ? await widget.service.readGalvanizationDetector()
        : await widget.service.readMagneticPuttyDetector();
    if (!mounted) {
      return;
    }
    setState(() {
      _snapshot = snapshot;
      _currentValue = snapshot.current;
      _loading = false;
    });
  }

  Future<void> _save() async {
    final DeviceDetectorSnapshot? snapshot = _snapshot;
    final int? value = _currentValue;
    if (snapshot == null || value == null) {
      return;
    }
    if (widget.kind == DetectorKind.galvanized) {
      await widget.service.writeGalvanizationDetector(value);
    } else {
      await widget.service.writeMagneticPuttyDetector(value);
    }
    if (!mounted) {
      return;
    }
    ScaffoldMessenger.of(context).showSnackBar(
      SnackBar(content: Text(_l(widget.language, 'Значение отправлено в прибор', 'Value sent to the device'))),
    );
  }

  @override
  Widget build(BuildContext context) {
    final String title = widget.kind == DetectorKind.galvanized
        ? _l(widget.language, 'Детектор оцинковки', 'Zinc coating detector')
        : _l(widget.language, 'Детектор магнитной шпаклевки', 'Magnetic filler detector');
    return Scaffold(
      appBar: AppBar(
        title: Text(title),
        actions: <Widget>[
          IconButton(
            onPressed: _loading ? null : _load,
            icon: const Icon(Icons.refresh),
          ),
        ],
      ),
      body: _loading
          ? const Center(child: CircularProgressIndicator())
          : _snapshot == null
              ? Center(child: Text(_l(widget.language, 'Нет данных', 'No data')))
              : Padding(
                  padding: const EdgeInsets.all(16),
                  child: Column(
                    crossAxisAlignment: CrossAxisAlignment.stretch,
                    children: <Widget>[
                      Card(
                        child: Padding(
                          padding: const EdgeInsets.all(16),
                          child: Column(
                            crossAxisAlignment: CrossAxisAlignment.start,
                            children: <Widget>[
                              Text(
                                _l(widget.language, 'Текущее значение', 'Current value'),
                                style: Theme.of(context).textTheme.titleMedium,
                              ),
                              const SizedBox(height: 8),
                              Text(
                                '${_currentValue ?? _snapshot!.current}',
                                style: Theme.of(context).textTheme.headlineMedium,
                              ),
                              const SizedBox(height: 16),
                              Slider(
                                min: _snapshot!.min.toDouble(),
                                max: _snapshot!.max.toDouble(),
                                value: (_currentValue ?? _snapshot!.current)
                                    .clamp(_snapshot!.min, _snapshot!.max)
                                    .toDouble(),
                                divisions:
                                    (_snapshot!.max - _snapshot!.min).clamp(1, 500),
                                onChanged: (double value) {
                                  setState(() {
                                    _currentValue = value.round();
                                  });
                                },
                              ),
                              Wrap(
                                spacing: 12,
                                runSpacing: 8,
                                children: <Widget>[
                                  _CompactInfoChip(
                                    label: _l(widget.language, 'Мин', 'Min'),
                                    value: '${_snapshot!.min}',
                                  ),
                                  _CompactInfoChip(
                                    label: _l(widget.language, 'Макс', 'Max'),
                                    value: '${_snapshot!.max}',
                                  ),
                                  _CompactInfoChip(
                                    label: _l(widget.language, 'По умолчанию', 'Default'),
                                    value: '${_snapshot!.defaultValue}',
                                  ),
                                  _CompactInfoChip(
                                    label: _l(widget.language, 'Шаг', 'Step'),
                                    value: '${_snapshot!.divisor}',
                                  ),
                                ],
                              ),
                            ],
                          ),
                        ),
                      ),
                      const SizedBox(height: 16),
                      FilledButton(
                        onPressed: () {
                          setState(() {
                            _currentValue = _snapshot!.defaultValue;
                          });
                        },
                        child: Text(_l(widget.language, 'По умолчанию', 'Default')),
                      ),
                      const SizedBox(height: 12),
                      FilledButton(
                        onPressed: _save,
                        child: Text(_l(widget.language, 'Сохранить в прибор', 'Save to device')),
                      ),
                    ],
                  ),
                ),
    );
  }
}

class CalibrationSettingsScreen extends StatefulWidget {
  const CalibrationSettingsScreen({
    super.key,
    required this.language,
    required this.service,
  });

  final AppLanguage language;
  final ThicknessGaugeService service;

  @override
  State<CalibrationSettingsScreen> createState() =>
      _CalibrationSettingsScreenState();
}

class _CalibrationSettingsScreenState extends State<CalibrationSettingsScreen> {
  DeviceCalibrationSnapshot? _feCalibration;
  DeviceCalibrationSnapshot? _nfeCalibration;
  bool _loading = true;

  @override
  void initState() {
    super.initState();
    unawaited(_reload());
  }

  Future<void> _reload() async {
    setState(() {
      _loading = true;
    });
    final DeviceCalibrationSnapshot fe =
        await widget.service.readCalibration(isFe: true);
    final DeviceCalibrationSnapshot nfe =
        await widget.service.readCalibration(isFe: false);
    if (!mounted) {
      return;
    }
    setState(() {
      _feCalibration = fe;
      _nfeCalibration = nfe;
      _loading = false;
    });
  }

  Future<void> _clear(bool isFe) async {
    await widget.service.clearCalibration(isFe: isFe);
    await Future<void>.delayed(const Duration(milliseconds: 500));
    await _reload();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text(_l(widget.language, 'Калибровки', 'Calibrations')),
        actions: <Widget>[
          IconButton(
            onPressed: _loading ? null : _reload,
            icon: const Icon(Icons.refresh),
          ),
        ],
      ),
      body: _loading
          ? const Center(child: CircularProgressIndicator())
          : ListView(
              padding: const EdgeInsets.all(16),
              children: <Widget>[
                _CalibrationCard(
                  language: widget.language,
                  title: 'FE',
                  snapshot: _feCalibration,
                  onClear: () => _clear(true),
                ),
                const SizedBox(height: 16),
                _CalibrationCard(
                  language: widget.language,
                  title: 'NFE',
                  snapshot: _nfeCalibration,
                  onClear: () => _clear(false),
                ),
              ],
            ),
    );
  }
}

class GaugeInfoScreen extends StatefulWidget {
  const GaugeInfoScreen({
    super.key,
    required this.language,
    required this.service,
  });

  final AppLanguage language;
  final ThicknessGaugeService service;

  @override
  State<GaugeInfoScreen> createState() => _GaugeInfoScreenState();
}

class _GaugeInfoScreenState extends State<GaugeInfoScreen> {
  DeviceInfoSnapshot? _snapshot;
  bool _loading = true;

  @override
  void initState() {
    super.initState();
    unawaited(_load());
  }

  Future<void> _load() async {
    setState(() {
      _loading = true;
    });
    try {
      final DeviceInfoSnapshot snapshot = await widget.service
          .readDeviceInfo()
          .timeout(const Duration(seconds: 5));
      if (mounted) {
        setState(() {
          _snapshot = snapshot;
        });
      }
    } catch (_) {
      if (mounted) {
        setState(() {
          _snapshot = null;
        });
      }
    }
    if (!mounted) {
      return;
    }
    setState(() {
      _loading = false;
    });
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title:
            Text(_l(widget.language, 'Информация о толщиномере', 'Gauge information')),
        actions: <Widget>[
          IconButton(
            onPressed: _loading ? null : _load,
            icon: const Icon(Icons.refresh),
          ),
        ],
      ),
      body: _loading
          ? const Center(child: CircularProgressIndicator())
          : _snapshot == null
              ? Center(child: Text(_l(widget.language, 'Нет данных', 'No data')))
              : ListView(
                  padding: const EdgeInsets.all(16),
                  children: <Widget>[
                    _InfoTile(
                      title: _l(widget.language, 'Название', 'Name'),
                      value: _snapshot!.deviceName,
                    ),
                    _InfoTile(
                      title: _l(widget.language, 'Серийный номер', 'Serial number'),
                      value: _snapshot!.serialNumber,
                    ),
                    _InfoTile(
                      title: _l(widget.language, 'Версия ПО', 'Software version'),
                      value: _snapshot!.softwareVersionHex,
                    ),
                    _InfoTile(
                      title: _l(widget.language, 'Дата производства', 'Production date'),
                      value: _snapshot!.dateProducedHex,
                    ),
                    _InfoTile(
                      title: _l(widget.language, 'Номер устройства', 'Device number'),
                      value: _snapshot!.deviceNumberHex,
                    ),
                    _InfoTile(
                      title: _l(widget.language, 'Макс. толщина', 'Max thickness'),
                      value: '${_snapshot!.maxMeasureThickness}',
                    ),
                    _InfoTile(
                      title: _l(widget.language, 'Низкий заряд', 'Low battery threshold'),
                      value: '${_snapshot!.lowBatteryThreshold}',
                    ),
                    _InfoTile(
                      title: _l(widget.language, 'Батарея', 'Battery result'),
                      value: '${_snapshot!.batteryResult}',
                    ),
                  ],
                ),
    );
  }
}

class AppInfoScreen extends StatefulWidget {
  const AppInfoScreen({
    super.key,
    required this.language,
    required this.service,
  });

  final AppLanguage language;
  final ThicknessGaugeService service;

  @override
  State<AppInfoScreen> createState() => _AppInfoScreenState();
}

class _AppInfoScreenState extends State<AppInfoScreen> {
  AppInfoSnapshot? _snapshot;

  @override
  void initState() {
    super.initState();
    unawaited(_load());
  }

  Future<void> _load() async {
    final AppInfoSnapshot snapshot = await widget.service.getAppInfo();
    if (!mounted) {
      return;
    }
    setState(() {
      _snapshot = snapshot;
    });
  }

  @override
  Widget build(BuildContext context) {
    final AppInfoSnapshot? snapshot = _snapshot;
    return Scaffold(
      appBar: AppBar(
        title: Text(_l(widget.language, 'О приложении', 'About the app')),
      ),
      body: snapshot == null
          ? const Center(child: CircularProgressIndicator())
          : ListView(
              padding: const EdgeInsets.all(16),
              children: <Widget>[
                _InfoTile(
                  title: _l(widget.language, 'Приложение', 'Application'),
                  value: snapshot.appName,
                ),
                _InfoTile(
                  title: _l(widget.language, 'Пакет', 'Package'),
                  value: snapshot.packageName,
                ),
                _InfoTile(
                  title: _l(widget.language, 'Версия', 'Version'),
                  value: snapshot.versionName,
                ),
                _InfoTile(
                  title:
                      _l(widget.language, 'Поддерживаемые приборы', 'Supported devices'),
                  value: 'CarSys Avtopodbor, CarSys Avtoexpert',
                ),
              ],
            ),
    );
  }
}

class SupportScreen extends StatelessWidget {
  const SupportScreen({
    super.key,
    required this.language,
    required this.onOpenManual,
    required this.onOpenSupport,
  });

  final AppLanguage language;
  final VoidCallback onOpenManual;
  final VoidCallback onOpenSupport;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text(_l(language, 'Поддержка', 'Support')),
      ),
      body: ListView(
        padding: const EdgeInsets.all(16),
        children: <Widget>[
          _ActionCard(
            title: _l(language, 'Руководство пользователя', 'User manual'),
            subtitle: 'https://car-sys.com/ru/android-app-ru/',
            onTap: onOpenManual,
          ),
          const SizedBox(height: 12),
          _ActionCard(
            title: _l(language, 'Техническая поддержка', 'Technical support'),
            subtitle: 'https://car-sys.com/ru/garantia/',
            onTap: onOpenSupport,
          ),
        ],
      ),
    );
  }
}

class ThicknessTableScreen extends StatefulWidget {
  const ThicknessTableScreen({
    super.key,
    required this.language,
  });

  final AppLanguage language;

  @override
  State<ThicknessTableScreen> createState() => _ThicknessTableScreenState();
}

class _ThicknessTableScreenState extends State<ThicknessTableScreen> {
  late Future<List<_ThicknessTableRow>> _rowsFuture;
  String _query = '';

  @override
  void initState() {
    super.initState();
    _rowsFuture = _loadRows();
  }

  Future<List<_ThicknessTableRow>> _loadRows() async {
    final String html = await rootBundle.loadString(
      'assets/html/tolshchina_lkp.html',
    );
    final RegExp rowExp = RegExp(
      r'<tr>\s*<td>(.*?)</td>\s*<td>(.*?)</td>\s*<td>(.*?)</td>\s*<td>(.*?)</td>\s*</tr>',
      caseSensitive: false,
      dotAll: true,
    );

    return rowExp.allMatches(html).map((RegExpMatch match) {
      return _ThicknessTableRow(
        brand: _normalizeHtmlCell(match.group(1) ?? ''),
        model: _normalizeHtmlCell(match.group(2) ?? ''),
        year: _normalizeHtmlCell(match.group(3) ?? ''),
        thickness: _normalizeHtmlCell(match.group(4) ?? ''),
      );
    }).toList(growable: false);
  }

  String _normalizeHtmlCell(String input) {
    return input
        .replaceAll(RegExp(r'<[^>]+>'), ' ')
        .replaceAll('&nbsp;', ' ')
        .replaceAll('&amp;', '&')
        .replaceAll('&quot;', '"')
        .replaceAll('&#39;', "'")
        .replaceAll('&ndash;', '-')
        .replaceAll('&mdash;', '-')
        .replaceAll('&micro;', '\u00B5')
        .replaceAll('&mu;', '\u00B5')
        .replaceAll('&plusmn;', '\u00B1')
        .replaceAll('&lt;', '<')
        .replaceAll('&gt;', '>')
        .replaceAll(RegExp(r'\s+'), ' ')
        .trim();
  }

  @override
  Widget build(BuildContext context) {
    final bool isRussian = widget.language == AppLanguage.russian;
    return Scaffold(
      appBar: AppBar(
        title: Text(_l(widget.language, 'Таблица толщин', 'Thickness table')),
      ),
      body: FutureBuilder<List<_ThicknessTableRow>>(
        future: _rowsFuture,
        builder: (
          BuildContext context,
          AsyncSnapshot<List<_ThicknessTableRow>> snapshot,
        ) {
          if (snapshot.connectionState != ConnectionState.done) {
            return const Center(child: CircularProgressIndicator());
          }
          final List<_ThicknessTableRow> rows =
              snapshot.data ?? const <_ThicknessTableRow>[];
          final String query = _query.trim().toLowerCase();
          final List<_ThicknessTableRow> filtered = query.isEmpty
              ? rows
              : rows.where((_ThicknessTableRow row) {
                  return '${row.brand} ${row.model} ${row.year} ${row.thickness}'
                      .toLowerCase()
                      .contains(query);
                }).toList(growable: false);

          return Column(
            children: <Widget>[
              Padding(
                padding: const EdgeInsets.fromLTRB(16, 16, 16, 10),
                child: TextField(
                  onChanged: (String value) {
                    setState(() {
                      _query = value;
                    });
                  },
                  decoration: InputDecoration(
                    hintText: _l(
                      widget.language,
                      'Поиск по марке или модели',
                      'Search by brand or model',
                    ),
                    prefixIcon: const Icon(Icons.search),
                    border: OutlineInputBorder(
                      borderRadius: BorderRadius.circular(14),
                    ),
                  ),
                ),
              ),
              Padding(
                padding: const EdgeInsets.symmetric(horizontal: 16),
                child: Align(
                  alignment: Alignment.centerLeft,
                  child: Text(
                    isRussian
                        ? 'Записей: ${filtered.length}'
                        : 'Entries: ${filtered.length}',
                  ),
                ),
              ),
              const SizedBox(height: 10),
              Expanded(
                child: filtered.isEmpty
                    ? Center(
                        child: Text(
                          _l(
                            widget.language,
                            'Ничего не найдено',
                            'Nothing found',
                          ),
                        ),
                      )
                    : SingleChildScrollView(
                        padding: const EdgeInsets.fromLTRB(16, 0, 16, 16),
                        scrollDirection: Axis.horizontal,
                        child: ConstrainedBox(
                          constraints: BoxConstraints(
                            minWidth: MediaQuery.of(context).size.width - 32,
                          ),
                          child: SingleChildScrollView(
                            child: DataTable(
                              columns: <DataColumn>[
                                DataColumn(
                                  label: Text(
                                    _l(widget.language, 'Марка', 'Brand'),
                                  ),
                                ),
                                DataColumn(
                                  label: Text(
                                    _l(widget.language, 'Модель', 'Model'),
                                  ),
                                ),
                                DataColumn(
                                  label: Text(_l(widget.language, 'Год', 'Year')),
                                ),
                                DataColumn(
                                  label: Text(
                                    _l(
                                      widget.language,
                                      'Толщина, мкм',
                                      'Thickness, \u00B5m',
                                    ),
                                  ),
                                ),
                              ],
                              rows: filtered.map((_ThicknessTableRow row) {
                                return DataRow(
                                  cells: <DataCell>[
                                    DataCell(Text(row.brand)),
                                    DataCell(Text(row.model)),
                                    DataCell(Text(row.year)),
                                    DataCell(Text(row.thickness)),
                                  ],
                                );
                              }).toList(growable: false),
                            ),
                          ),
                        ),
                      ),
              ),
            ],
          );
        },
      ),
    );
  }
}

class _ThicknessTableRow {
  const _ThicknessTableRow({
    required this.brand,
    required this.model,
    required this.year,
    required this.thickness,
  });

  final String brand;
  final String model;
  final String year;
  final String thickness;
}

class DebugInfoScreen extends StatefulWidget {
  const DebugInfoScreen({
    super.key,
    required this.language,
    required this.logs,
    required this.onClear,
  });

  final AppLanguage language;
  final List<String> logs;
  final VoidCallback onClear;

  @override
  State<DebugInfoScreen> createState() => _DebugInfoScreenState();
}

class _DebugInfoScreenState extends State<DebugInfoScreen> {

  @override
  Widget build(BuildContext context) {
    final String text = widget.logs.isEmpty ? '-' : widget.logs.join('\n');
    return Scaffold(
      appBar: AppBar(
        title: Text(_l(widget.language, 'Отладочная информация', 'Debug information')),
        actions: <Widget>[
          IconButton(
            onPressed: () {
              Clipboard.setData(ClipboardData(text: text));
              ScaffoldMessenger.of(context).showSnackBar(
                SnackBar(content: Text(_l(widget.language, 'Лог скопирован', 'Log copied'))),
              );
            },
            icon: const Icon(Icons.copy_all_outlined),
          ),
          IconButton(
            onPressed: () {
              widget.onClear();
              setState(() {});
            },
            icon: const Icon(Icons.delete_outline),
          ),
        ],
      ),
      body: Padding(
        padding: const EdgeInsets.all(16),
        child: SelectableText(
          text,
          style: const TextStyle(fontFamily: 'monospace', fontSize: 13, height: 1.4),
        ),
      ),
    );
  }
}

class _BrandCard extends StatelessWidget {
  const _BrandCard({
    required this.language,
    required this.brand,
    required this.bodyNames,
    required this.onAddModel,
    required this.onRemoveBrand,
    required this.onRemoveModel,
  });

  final AppLanguage language;
  final ReportBrand brand;
  final Map<String, String> bodyNames;
  final VoidCallback onAddModel;
  final VoidCallback onRemoveBrand;
  final ValueChanged<ReportModel> onRemoveModel;

  @override
  Widget build(BuildContext context) {
    return Card(
      margin: const EdgeInsets.only(bottom: 12),
      child: ExpansionTile(
        title: Text(brand.name),
        subtitle: Text(
          _l(language, 'Моделей: ${brand.models.length}', 'Models: ${brand.models.length}'),
        ),
        trailing: IconButton(
          onPressed: onRemoveBrand,
          icon: const Icon(Icons.delete_outline),
        ),
        childrenPadding: const EdgeInsets.fromLTRB(16, 0, 16, 16),
        children: <Widget>[
          for (final ReportModel model in brand.models)
            ListTile(
              contentPadding: EdgeInsets.zero,
              title: Text(model.name),
              subtitle: Text(bodyNames[model.defaultBodyId] ?? model.defaultBodyId),
              trailing: IconButton(
                onPressed: () => onRemoveModel(model),
                icon: const Icon(Icons.close),
              ),
            ),
          Align(
            alignment: Alignment.centerLeft,
            child: OutlinedButton.icon(
              onPressed: onAddModel,
              icon: const Icon(Icons.add),
              label: Text(_l(language, 'Добавить модель', 'Add model')),
            ),
          ),
        ],
      ),
    );
  }
}

class _NamedOptionCardList extends StatelessWidget {
  const _NamedOptionCardList({
    required this.language,
    required this.imageLabel,
    required this.items,
    required this.emptyLabel,
    required this.onRemove,
    required this.onEditImagePath,
  });

  final AppLanguage language;
  final String imageLabel;
  final List<NamedOption> items;
  final String emptyLabel;
  final ValueChanged<NamedOption> onRemove;
  final ValueChanged<NamedOption> onEditImagePath;

  @override
  Widget build(BuildContext context) {
    if (items.isEmpty) {
      return Card(
        child: Padding(
          padding: const EdgeInsets.all(16),
          child: Text(emptyLabel),
        ),
      );
    }
    return Column(
      children: items.map((NamedOption item) {
        return Card(
          margin: const EdgeInsets.only(bottom: 8),
          child: Padding(
            padding: const EdgeInsets.symmetric(vertical: 8),
            child: ListTile(
              leading: _NamedOptionImagePreview(
                imagePath: item.imagePath,
                fallbackIcon: Icons.image_outlined,
              ),
              title: Text(item.name),
              subtitle: Text(
                item.imagePath == null || item.imagePath!.isEmpty
                    ? _l(language, '$imageLabel не добавлен', 'No $imageLabel')
                    : _l(language, '$imageLabel добавлен', '$imageLabel added'),
                maxLines: 1,
                overflow: TextOverflow.ellipsis,
              ),
              trailing: Wrap(
                spacing: 2,
                children: <Widget>[
                  IconButton(
                    tooltip: _l(language, 'Изменить изображение', 'Edit image'),
                    onPressed: () => onEditImagePath(item),
                    icon: const Icon(Icons.photo_camera_outlined),
                  ),
                  IconButton(
                    tooltip: _l(language, 'Удалить', 'Delete'),
                    onPressed: () => onRemove(item),
                    icon: const Icon(Icons.delete_outline),
                  ),
                ],
              ),
            ),
          ),
        );
      }).toList(growable: false),
    );
  }
}

class _NamedOptionImagePreview extends StatelessWidget {
  const _NamedOptionImagePreview({
    required this.imagePath,
    required this.fallbackIcon,
  });

  final String? imagePath;
  final IconData fallbackIcon;

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);
    final String? path = imagePath?.trim();
    final bool hasImage = path != null && path.isNotEmpty;
    final File? imageFile = hasImage ? File(path) : null;

    return ClipRRect(
      borderRadius: BorderRadius.circular(8),
      child: Container(
        width: 52,
        height: 52,
        color: theme.colorScheme.onSurface.withValues(alpha: 0.08),
        child: imageFile != null && imageFile.existsSync()
            ? Image.file(imageFile, fit: BoxFit.cover)
            : Icon(
                fallbackIcon,
                color: theme.colorScheme.onSurface.withValues(alpha: 0.55),
              ),
      ),
    );
  }
}

class _CalibrationCard extends StatelessWidget {
  const _CalibrationCard({
    required this.language,
    required this.title,
    required this.snapshot,
    required this.onClear,
  });

  final AppLanguage language;
  final String title;
  final DeviceCalibrationSnapshot? snapshot;
  final VoidCallback onClear;

  @override
  Widget build(BuildContext context) {
    final DeviceCalibrationSnapshot? data = snapshot;
    return Card(
      child: Padding(
        padding: const EdgeInsets.all(16),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: <Widget>[
            Row(
              children: <Widget>[
                Expanded(
                  child: Text(title, style: Theme.of(context).textTheme.titleLarge),
                ),
                TextButton(
                  onPressed: onClear,
                  child: Text(_l(language, 'Очистить', 'Clear')),
                ),
              ],
            ),
            const SizedBox(height: 8),
            if (data == null)
              Text(_l(language, 'Нет данных', 'No data'))
            else
              Table(
                columnWidths: const <int, TableColumnWidth>{
                  0: IntrinsicColumnWidth(),
                  1: FlexColumnWidth(),
                  2: FlexColumnWidth(),
                },
                defaultVerticalAlignment: TableCellVerticalAlignment.middle,
                children: <TableRow>[
                  TableRow(
                    children: <Widget>[
                      _TableHeaderCell(text: '#'),
                      _TableHeaderCell(text: _l(language, 'Значение', 'Value')),
                      _TableHeaderCell(text: _l(language, 'Отображение', 'Display')),
                    ],
                  ),
                  for (int index = 0; index < data.values.length; index++)
                    TableRow(
                      children: <Widget>[
                        _TableValueCell(text: '${index + 1}'),
                        _TableValueCell(text: '${data.values[index]}'),
                        _TableValueCell(text: '${data.displays[index]}'),
                      ],
                    ),
                ],
              ),
          ],
        ),
      ),
    );
  }
}

class _InfoTile extends StatelessWidget {
  const _InfoTile({
    required this.title,
    required this.value,
  });

  final String title;
  final String value;

  @override
  Widget build(BuildContext context) {
    return Card(
      margin: const EdgeInsets.only(bottom: 10),
      child: ListTile(
        title: Text(title),
        subtitle: Text(value),
      ),
    );
  }
}

class _ActionCard extends StatelessWidget {
  const _ActionCard({
    required this.title,
    required this.subtitle,
    required this.onTap,
  });

  final String title;
  final String subtitle;
  final VoidCallback onTap;

  @override
  Widget build(BuildContext context) {
    return Card(
      child: ListTile(
        onTap: onTap,
        title: Text(title),
        subtitle: Text(subtitle),
        trailing: const Icon(Icons.chevron_right),
      ),
    );
  }
}

class _CompactInfoChip extends StatelessWidget {
  const _CompactInfoChip({
    required this.label,
    required this.value,
  });

  final String label;
  final String value;

  @override
  Widget build(BuildContext context) {
    return Chip(label: Text('$label: $value'));
  }
}

class _TableHeaderCell extends StatelessWidget {
  const _TableHeaderCell({required this.text});

  final String text;

  @override
  Widget build(BuildContext context) {
    return Padding(
      padding: const EdgeInsets.symmetric(vertical: 6),
      child: Text(
        text,
        style: const TextStyle(fontWeight: FontWeight.w700),
      ),
    );
  }
}

class _TableValueCell extends StatelessWidget {
  const _TableValueCell({required this.text});

  final String text;

  @override
  Widget build(BuildContext context) {
    return Padding(
      padding: const EdgeInsets.symmetric(vertical: 6),
      child: Text(text),
    );
  }
}

class _ModelInputResult {
  const _ModelInputResult({
    required this.name,
    required this.defaultBodyId,
  });

  final String name;
  final String defaultBodyId;
}

class _ModelInputDialog extends StatefulWidget {
  const _ModelInputDialog({
    required this.language,
    required this.bodies,
  });

  final AppLanguage language;
  final List<CarBodyOption> bodies;

  @override
  State<_ModelInputDialog> createState() => _ModelInputDialogState();
}

class _ModelInputDialogState extends State<_ModelInputDialog> {
  final TextEditingController _controller = TextEditingController();
  late String _selectedBodyId;

  @override
  void initState() {
    super.initState();
    _selectedBodyId = widget.bodies.first.id;
  }

  @override
  void dispose() {
    _controller.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return AlertDialog(
      title: Text(_l(widget.language, 'Новая модель', 'New model')),
      content: Column(
        mainAxisSize: MainAxisSize.min,
        children: <Widget>[
          TextField(
            controller: _controller,
            decoration: InputDecoration(
              labelText: _l(widget.language, 'Название модели', 'Model name'),
            ),
          ),
          const SizedBox(height: 12),
          DropdownButtonFormField<String>(
            initialValue: _selectedBodyId,
            decoration: InputDecoration(
              labelText: _l(widget.language, 'Кузов по умолчанию', 'Default body'),
            ),
            items: widget.bodies.map((CarBodyOption body) {
              return DropdownMenuItem<String>(
                value: body.id,
                child: Text(body.name),
              );
            }).toList(growable: false),
            onChanged: (String? value) {
              if (value == null) {
                return;
              }
              setState(() {
                _selectedBodyId = value;
              });
            },
          ),
        ],
      ),
      actions: <Widget>[
        TextButton(
          onPressed: () => Navigator.of(context).pop(),
          child: Text(_l(widget.language, 'Отмена', 'Cancel')),
        ),
        FilledButton(
          onPressed: () {
            final String value = _controller.text.trim();
            if (value.isEmpty) {
              return;
            }
            Navigator.of(context).pop(
              _ModelInputResult(
                name: value,
                defaultBodyId: _selectedBodyId,
              ),
            );
          },
          child: Text(_l(widget.language, 'Сохранить', 'Save')),
        ),
      ],
    );
  }
}

Future<String?> _showTextInputDialog(
  BuildContext context, {
  required String title,
  required String label,
  String initialValue = '',
}) {
  final TextEditingController controller = TextEditingController(
    text: initialValue,
  );
  return showDialog<String>(
    context: context,
    builder: (BuildContext context) {
      return AlertDialog(
        title: Text(title),
        content: TextField(
          controller: controller,
          decoration: InputDecoration(labelText: label),
          autofocus: true,
        ),
        actions: <Widget>[
          TextButton(
            onPressed: () => Navigator.of(context).pop(),
            child: const Text('Cancel'),
          ),
          FilledButton(
            onPressed: () {
              final String value = controller.text.trim();
              if (value.isEmpty && initialValue.isEmpty) {
                return;
              }
              Navigator.of(context).pop(value);
            },
            child: const Text('OK'),
          ),
        ],
      );
    },
  ).whenComplete(controller.dispose);
}
