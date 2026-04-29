import 'package:flutter/material.dart';

import '../app_settings.dart';
import '../models/app_models.dart';

class ReportScreen extends StatefulWidget {
  const ReportScreen({
    super.key,
    required this.language,
    required this.draft,
    required this.brands,
    required this.bodies,
    required this.companies,
    required this.experts,
    required this.isConnected,
    this.isCatalogLoading = false,
    this.onBrandChanged,
    this.onModelChanged,
    this.onBodyChanged,
    this.onCompanyChanged,
    this.onExpertChanged,
    this.onStartPressed,
  });

  final AppLanguage language;
  final ReportDraft draft;
  final List<ReportBrand> brands;
  final List<CarBodyOption> bodies;
  final List<NamedOption> companies;
  final List<NamedOption> experts;
  final bool isConnected;
  final bool isCatalogLoading;
  final ValueChanged<ReportBrand>? onBrandChanged;
  final ValueChanged<ReportModel>? onModelChanged;
  final ValueChanged<CarBodyOption>? onBodyChanged;
  final ValueChanged<NamedOption>? onCompanyChanged;
  final ValueChanged<NamedOption>? onExpertChanged;
  final VoidCallback? onStartPressed;

  @override
  State<ReportScreen> createState() => _ReportScreenState();
}

class _ReportScreenState extends State<ReportScreen> {
  Future<void> _showOptionSheet<T>({
    required String title,
    required List<T> options,
    required String Function(T item) labelOf,
    required ValueChanged<T> onSelected,
    bool searchable = false,
    String? searchHint,
  }) async {
    final T? result = await showModalBottomSheet<T>(
      context: context,
      isScrollControlled: true,
      backgroundColor: Colors.transparent,
      builder: (BuildContext context) {
        return _OptionSheet<T>(
          title: title,
          options: options,
          labelOf: labelOf,
          searchable: searchable,
          searchHint: searchHint,
        );
      },
    );

    if (result != null) {
      onSelected(result);
    }
  }

  @override
  Widget build(BuildContext context) {
    final AppStrings strings = AppStrings.of(widget.language);
    final ThemeData theme = Theme.of(context);
    final bool isDark = theme.brightness == Brightness.dark;
    final ReportBrand? selectedBrand = widget.brands
        .cast<ReportBrand?>()
        .firstWhere(
          (ReportBrand? brand) => brand?.name == widget.draft.brand,
          orElse: () => null,
        );
    final List<ReportModel> availableModels =
        selectedBrand?.models ?? const <ReportModel>[];
    final String bodyLabel =
        widget.draft.carBody?.name ?? strings.reportNotSelected;
    final bool interactionsEnabled = !widget.isCatalogLoading;

    return SafeArea(
      bottom: false,
      child: ColoredBox(
        color: theme.colorScheme.surface,
        child: ListView(
          padding: const EdgeInsets.fromLTRB(12, 14, 12, 24),
          children: <Widget>[
            Text(
              strings.reportTitle,
              textAlign: TextAlign.center,
              style: TextStyle(
                color: theme.colorScheme.onSurface,
                fontSize: 18,
                fontWeight: FontWeight.w800,
                letterSpacing: 0.5,
              ),
            ),
            const SizedBox(height: 8),
            Text(
              strings.reportSubtitle,
              textAlign: TextAlign.center,
              style: TextStyle(
                color: isDark
                    ? const Color(0xFF96A0AD)
                    : const Color(0xFF6B7280),
                fontSize: 14,
                fontWeight: FontWeight.w600,
              ),
            ),
            const SizedBox(height: 18),
            if (widget.isCatalogLoading) ...<Widget>[
              Container(
                padding: const EdgeInsets.all(14),
                decoration: BoxDecoration(
                  color: isDark ? const Color(0xFF1B2027) : Colors.white,
                  borderRadius: BorderRadius.circular(16),
                  border: Border.all(
                    color: isDark
                        ? const Color(0xFF2D3640)
                        : const Color(0xFFE1E6EF),
                  ),
                ),
                child: const LinearProgressIndicator(minHeight: 6),
              ),
              const SizedBox(height: 10),
            ],
            _ReportTile(
              title: strings.reportBrand,
              value: widget.draft.brand ?? strings.reportNotSelected,
              isDark: isDark,
              enabled: interactionsEnabled,
              onTap: () {
                _showOptionSheet<ReportBrand>(
                  title: strings.reportBrand,
                  options: widget.brands,
                  labelOf: (ReportBrand item) => item.name,
                  searchable: true,
                  searchHint: strings.reportSearchBrand,
                  onSelected: widget.onBrandChanged ?? (_) {},
                );
              },
            ),
            const SizedBox(height: 10),
            _ReportTile(
              title: strings.reportModel,
              value: widget.draft.model ?? strings.reportNotSelected,
              isDark: isDark,
              enabled: interactionsEnabled && selectedBrand != null,
              onTap: selectedBrand == null
                  ? null
                  : () {
                      _showOptionSheet<ReportModel>(
                        title: strings.reportModel,
                        options: availableModels,
                        labelOf: (ReportModel item) => item.name,
                        searchable: true,
                        searchHint: strings.reportSearchModel,
                        onSelected: widget.onModelChanged ?? (_) {},
                      );
                    },
            ),
            const SizedBox(height: 10),
            _ReportTile(
              title: strings.reportBody,
              value: bodyLabel,
              isDark: isDark,
              enabled: interactionsEnabled,
              leading: widget.draft.carBody == null
                  ? null
                  : Icon(
                      widget.draft.carBody!.icon,
                      color: theme.colorScheme.onSurface,
                      size: 18,
                    ),
              onTap: () {
                _showOptionSheet<CarBodyOption>(
                  title: strings.reportBody,
                  options: widget.bodies,
                  labelOf: (CarBodyOption item) => item.name,
                  onSelected: widget.onBodyChanged ?? (_) {},
                );
              },
            ),
            const SizedBox(height: 10),
            _ReportTile(
              title: strings.reportCompany,
              value: widget.draft.company ?? strings.reportNotSelected,
              isDark: isDark,
              enabled: interactionsEnabled,
              onTap: () {
                _showOptionSheet<NamedOption>(
                  title: strings.reportCompany,
                  options: widget.companies,
                  labelOf: (NamedOption item) => item.name,
                  onSelected: widget.onCompanyChanged ?? (_) {},
                );
              },
            ),
            const SizedBox(height: 10),
            _ReportTile(
              title: strings.reportExpert,
              value: widget.draft.expert ?? strings.reportNotSelected,
              isDark: isDark,
              enabled: interactionsEnabled,
              onTap: () {
                _showOptionSheet<NamedOption>(
                  title: strings.reportExpert,
                  options: widget.experts,
                  labelOf: (NamedOption item) => item.name,
                  onSelected: widget.onExpertChanged ?? (_) {},
                );
              },
            ),
            const SizedBox(height: 18),
            _ReportPreviewCard(
              language: widget.language,
              draft: widget.draft,
              isDark: isDark,
              isConnected: widget.isConnected,
            ),
            const SizedBox(height: 18),
            SizedBox(
              height: 52,
              child: FilledButton(
                onPressed: widget.draft.isComplete && interactionsEnabled
                    ? widget.onStartPressed
                    : null,
                style: FilledButton.styleFrom(
                  backgroundColor: isDark ? Colors.white : Colors.black,
                  foregroundColor: isDark ? Colors.black : Colors.white,
                  disabledBackgroundColor: isDark
                      ? const Color(0xFF2B313A)
                      : const Color(0xFFE5E7EB),
                  disabledForegroundColor: isDark
                      ? const Color(0xFF707A86)
                      : const Color(0xFF9CA3AF),
                  shape: RoundedRectangleBorder(
                    borderRadius: BorderRadius.circular(16),
                  ),
                ),
                child: Text(
                  strings.reportStart,
                  style: const TextStyle(
                    fontSize: 15,
                    fontWeight: FontWeight.w800,
                    letterSpacing: 0.4,
                  ),
                ),
              ),
            ),
          ],
        ),
      ),
    );
  }
}

class _ReportPreviewCard extends StatelessWidget {
  const _ReportPreviewCard({
    required this.language,
    required this.draft,
    required this.isDark,
    required this.isConnected,
  });

  final AppLanguage language;
  final ReportDraft draft;
  final bool isDark;
  final bool isConnected;

  @override
  Widget build(BuildContext context) {
    final AppStrings strings = AppStrings.of(language);
    final Color borderColor =
        isDark ? const Color(0xFF2D3640) : const Color(0xFFE1E6EF);
    final Color cardColor = isDark ? const Color(0xFF1B2027) : Colors.white;
    final Color secondary =
        isDark ? const Color(0xFF96A0AD) : const Color(0xFF6B7280);
    final Color main = isDark ? const Color(0xFFF5F7FA) : const Color(0xFF111111);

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
          Row(
            children: <Widget>[
              Container(
                width: 38,
                height: 38,
                decoration: BoxDecoration(
                  color: isConnected
                      ? const Color(0xFFDCFCE7)
                      : (isDark
                            ? const Color(0xFF26303A)
                            : const Color(0xFFF3F4F6)),
                  borderRadius: BorderRadius.circular(12),
                ),
                child: Icon(
                  isConnected
                      ? Icons.bluetooth_connected
                      : Icons.bluetooth_disabled,
                  color: isConnected
                      ? const Color(0xFF15803D)
                      : (isDark
                            ? const Color(0xFF96A0AD)
                            : const Color(0xFF6B7280)),
                ),
              ),
              const SizedBox(width: 12),
              Expanded(
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: <Widget>[
                    Text(
                      draft.isComplete
                          ? strings.reportDraftReady
                          : strings.reportDraftHint,
                      style: TextStyle(
                        color: main,
                        fontSize: 15,
                        fontWeight: FontWeight.w800,
                      ),
                    ),
                    const SizedBox(height: 4),
                    Text(
                      isConnected
                          ? strings.homeConnectedTo
                          : strings.reportConnectDevice,
                      style: TextStyle(
                        color: secondary,
                        fontSize: 13,
                        fontWeight: FontWeight.w600,
                      ),
                    ),
                  ],
                ),
              ),
            ],
          ),
          const SizedBox(height: 14),
          Container(
            width: double.infinity,
            padding: const EdgeInsets.all(14),
            decoration: BoxDecoration(
              color: isDark ? const Color(0xFF151A20) : const Color(0xFFF8FAFC),
              borderRadius: BorderRadius.circular(14),
            ),
            child: Row(
              children: <Widget>[
                Icon(
                  draft.carBody?.icon ?? Icons.directions_car_outlined,
                  color: main,
                  size: 28,
                ),
                const SizedBox(width: 12),
                Expanded(
                  child: Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: <Widget>[
                      Text(
                        draft.brand ?? strings.reportNotSelected,
                        style: TextStyle(
                          color: main,
                          fontSize: 16,
                          fontWeight: FontWeight.w800,
                        ),
                      ),
                      const SizedBox(height: 2),
                      Text(
                        draft.model ?? strings.reportNotSelected,
                        style: TextStyle(
                          color: secondary,
                          fontSize: 14,
                          fontWeight: FontWeight.w600,
                        ),
                      ),
                    ],
                  ),
                ),
                Text(
                  draft.carBody?.name ?? strings.reportNotSelected,
                  style: TextStyle(
                    color: secondary,
                    fontSize: 13,
                    fontWeight: FontWeight.w700,
                  ),
                ),
              ],
            ),
          ),
        ],
      ),
    );
  }
}

class _ReportTile extends StatelessWidget {
  const _ReportTile({
    required this.title,
    required this.value,
    required this.isDark,
    this.enabled = true,
    this.leading,
    this.onTap,
  });

  final String title;
  final String value;
  final bool isDark;
  final bool enabled;
  final Widget? leading;
  final VoidCallback? onTap;

  @override
  Widget build(BuildContext context) {
    final Color borderColor =
        isDark ? const Color(0xFF2D3640) : const Color(0xFFE1E6EF);
    final Color main = enabled
        ? (isDark ? const Color(0xFFF5F7FA) : const Color(0xFF111111))
        : const Color(0xFF9CA3AF);
    final Color secondary =
        isDark ? const Color(0xFF96A0AD) : const Color(0xFF6B7280);

    return Material(
      color: Colors.transparent,
      child: InkWell(
        borderRadius: BorderRadius.circular(16),
        onTap: enabled ? onTap : null,
        child: Container(
          padding: const EdgeInsets.symmetric(horizontal: 14, vertical: 13),
          decoration: BoxDecoration(
            color: isDark ? const Color(0xFF1B2027) : Colors.white,
            borderRadius: BorderRadius.circular(16),
            border: Border.all(color: borderColor),
          ),
          child: Row(
            children: <Widget>[
              if (leading != null) ...<Widget>[
                leading!,
                const SizedBox(width: 10),
              ],
              Expanded(
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: <Widget>[
                    Text(
                      title,
                      style: TextStyle(
                        color: secondary,
                        fontSize: 12,
                        fontWeight: FontWeight.w700,
                      ),
                    ),
                    const SizedBox(height: 4),
                    Text(
                      value,
                      style: TextStyle(
                        color: main,
                        fontSize: 16,
                        fontWeight: FontWeight.w800,
                      ),
                    ),
                  ],
                ),
              ),
              Icon(
                Icons.chevron_right,
                color: secondary,
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class _OptionSheet<T> extends StatefulWidget {
  const _OptionSheet({
    required this.title,
    required this.options,
    required this.labelOf,
    required this.searchable,
    this.searchHint,
  });

  final String title;
  final List<T> options;
  final String Function(T item) labelOf;
  final bool searchable;
  final String? searchHint;

  @override
  State<_OptionSheet<T>> createState() => _OptionSheetState<T>();
}

class _OptionSheetState<T> extends State<_OptionSheet<T>> {
  String _query = '';

  @override
  Widget build(BuildContext context) {
    final ThemeData theme = Theme.of(context);
    final bool isDark = theme.brightness == Brightness.dark;
    final MediaQueryData mediaQuery = MediaQuery.of(context);
    final double keyboardInset = mediaQuery.viewInsets.bottom;
    final double availableHeight =
        mediaQuery.size.height - mediaQuery.padding.top - keyboardInset - 24;
    final List<T> filtered = widget.options.where((T item) {
      return widget
          .labelOf(item)
          .toLowerCase()
          .contains(_query.trim().toLowerCase());
    }).toList();

    return AnimatedPadding(
      duration: const Duration(milliseconds: 180),
      curve: Curves.easeOut,
      padding: EdgeInsets.only(bottom: keyboardInset),
      child: ConstrainedBox(
        constraints: BoxConstraints(
          maxHeight: availableHeight.clamp(260.0, mediaQuery.size.height * 0.92),
        ),
        child: Container(
          decoration: BoxDecoration(
            color: isDark ? const Color(0xFF1B2027) : Colors.white,
            borderRadius: const BorderRadius.vertical(top: Radius.circular(28)),
          ),
          padding: const EdgeInsets.fromLTRB(18, 10, 18, 18),
          child: SafeArea(
            top: false,
            child: Column(
              mainAxisSize: MainAxisSize.min,
              children: <Widget>[
                Container(
                  width: 54,
                  height: 5,
                  decoration: BoxDecoration(
                    color: isDark ? const Color(0xFF4C5866) : const Color(0xFFB8C0CB),
                    borderRadius: BorderRadius.circular(999),
                  ),
                ),
                const SizedBox(height: 20),
                Text(
                  widget.title,
                  style: TextStyle(
                    color: theme.colorScheme.onSurface,
                    fontSize: 18,
                    fontWeight: FontWeight.w800,
                  ),
                ),
                if (widget.searchable) ...<Widget>[
                  const SizedBox(height: 14),
                  TextField(
                    onChanged: (String value) {
                      setState(() {
                        _query = value;
                      });
                    },
                    decoration: InputDecoration(
                      hintText: widget.searchHint,
                      hintStyle: TextStyle(
                        color: isDark
                            ? const Color(0xFF96A0AD)
                            : const Color(0xFF94A3B8),
                      ),
                      filled: true,
                      fillColor:
                          isDark ? const Color(0xFF151A20) : const Color(0xFFF8FAFC),
                      border: OutlineInputBorder(
                        borderRadius: BorderRadius.circular(14),
                        borderSide: BorderSide.none,
                      ),
                      prefixIcon: const Icon(Icons.search),
                    ),
                  ),
                ],
                const SizedBox(height: 14),
                Expanded(
                  child: ListView.separated(
                    shrinkWrap: true,
                    keyboardDismissBehavior:
                        ScrollViewKeyboardDismissBehavior.onDrag,
                    itemCount: filtered.length,
                    separatorBuilder: (_, _) => Divider(
                      height: 1,
                      color: isDark ? const Color(0xFF2D3640) : const Color(0xFFE5E7EB),
                    ),
                    itemBuilder: (BuildContext context, int index) {
                      final T item = filtered[index];
                      return ListTile(
                        contentPadding: EdgeInsets.zero,
                        title: Text(
                          widget.labelOf(item),
                          style: TextStyle(
                            color: theme.colorScheme.onSurface,
                            fontWeight: FontWeight.w700,
                          ),
                        ),
                        onTap: () => Navigator.of(context).pop(item),
                      );
                    },
                  ),
                ),
              ],
            ),
          ),
        ),
      ),
    );
  }
}
