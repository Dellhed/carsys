import 'package:flutter/material.dart';

import 'app_settings.dart';
import 'screens/app_shell.dart';

void main() {
  runApp(const MainApp());
}

class MainApp extends StatefulWidget {
  const MainApp({super.key});

  @override
  State<MainApp> createState() => _MainAppState();
}

class _MainAppState extends State<MainApp> {
  AppLanguage _language = AppLanguage.russian;
  AppThemeVariant _theme = AppThemeVariant.light;

  void _setLanguage(AppLanguage language) {
    setState(() {
      _language = language;
    });
  }

  void _setTheme(AppThemeVariant theme) {
    setState(() {
      _theme = theme;
    });
  }

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      theme: buildAppTheme(AppThemeVariant.light),
      darkTheme: buildAppTheme(AppThemeVariant.dark),
      themeMode: _theme == AppThemeVariant.dark ? ThemeMode.dark : ThemeMode.light,
      home: AppShell(
        language: _language,
        theme: _theme,
        onLanguageChanged: _setLanguage,
        onThemeChanged: _setTheme,
      ),
    );
  }
}
