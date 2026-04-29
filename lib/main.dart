import 'package:flutter/material.dart';
import 'package:shared_preferences/shared_preferences.dart';

import 'app_settings.dart';
import 'screens/app_shell.dart';

Future<void> main() async {
  WidgetsFlutterBinding.ensureInitialized();
  final SharedPreferences prefs = await SharedPreferences.getInstance();
  runApp(MainApp(prefs: prefs));
}

class MainApp extends StatefulWidget {
  const MainApp({
    super.key,
    required this.prefs,
  });

  final SharedPreferences prefs;

  @override
  State<MainApp> createState() => _MainAppState();
}

class _MainAppState extends State<MainApp> {
  static const String _languageKey = 'app_language';
  static const String _themeKey = 'app_theme';

  late AppLanguage _language;
  late AppThemeVariant _theme;

  @override
  void initState() {
    super.initState();
    _language = _loadLanguage();
    _theme = _loadTheme();
  }

  AppLanguage _loadLanguage() {
    return switch (widget.prefs.getString(_languageKey)) {
      'english' => AppLanguage.english,
      _ => AppLanguage.russian,
    };
  }

  AppThemeVariant _loadTheme() {
    return switch (widget.prefs.getString(_themeKey)) {
      'dark' => AppThemeVariant.dark,
      _ => AppThemeVariant.light,
    };
  }

  void _setLanguage(AppLanguage language) {
    setState(() {
      _language = language;
    });
    widget.prefs.setString(
      _languageKey,
      language == AppLanguage.english ? 'english' : 'russian',
    );
  }

  void _setTheme(AppThemeVariant theme) {
    setState(() {
      _theme = theme;
    });
    widget.prefs.setString(
      _themeKey,
      theme == AppThemeVariant.dark ? 'dark' : 'light',
    );
  }

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      theme: buildAppTheme(AppThemeVariant.light),
      darkTheme: buildAppTheme(AppThemeVariant.dark),
      themeMode: _theme == AppThemeVariant.dark ? ThemeMode.dark : ThemeMode.light,
      home: AppShell(
        prefs: widget.prefs,
        language: _language,
        theme: _theme,
        onLanguageChanged: _setLanguage,
        onThemeChanged: _setTheme,
      ),
    );
  }
}
