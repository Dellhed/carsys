import 'package:flutter/material.dart';

enum AppLanguage { russian, english }

enum AppThemeVariant { light, dark }

enum AppUnit { millimeters, microns }

class AppStrings {
  const AppStrings._(this.language);

  final AppLanguage language;

  static AppStrings of(AppLanguage language) => AppStrings._(language);

  bool get isEnglish => language == AppLanguage.english;

  String get appTitle => 'CarSys';
  String get navHome => isEnglish ? 'Home' : 'Главная';
  String get navReport => isEnglish ? 'Report' : 'Отчет';
  String get navArchive => isEnglish ? 'Archive' : 'Архив';
  String get navSettings => isEnglish ? 'Settings' : 'Настройки';

  String get settingsTitle => isEnglish ? 'SETTINGS' : 'НАСТРОЙКИ';
  String get settingsLanguage => isEnglish ? 'Language' : 'Язык';
  String get settingsLanguageTitle =>
      isEnglish ? 'Choose app language' : 'Выберите язык приложения';
  String get settingsTheme => isEnglish ? 'Theme' : 'Тема';
  String get settingsThemeTitle =>
      isEnglish ? 'Choose app theme' : 'Выберите тему приложения';
  String get settingsTemplate =>
      isEnglish ? 'Report template' : 'Шаблон для отчета';
  String get settingsTemplateSubtitle => isEnglish
      ? 'Default automotive inspection template'
      : 'Стандартный шаблон осмотра автомобиля';
  String get settingsStats =>
      isEnglish ? 'Show statistics' : 'Показывать статистику';
  String get settingsDevice => isEnglish
      ? 'Use thickness gauge settings'
      : 'Использовать настройки толщиномера';
  String get settingsKeepScreenOn => isEnglish
      ? 'Keep screen on when gauge is connected'
      : '\u041d\u0435 \u043e\u0442\u043a\u043b\u044e\u0447\u0430\u0442\u044c \u044d\u043a\u0440\u0430\u043d \u043f\u0440\u0438 \u043f\u043e\u0434\u043a\u043b\u044e\u0447\u0435\u043d\u043d\u043e\u043c \u0442\u043e\u043b\u0449\u0438\u043d\u043e\u043c\u0435\u0440\u0435';
  String get settingsSound =>
      isEnglish ? 'Sound notifications' : 'Звуковые уведомления';
  String get settingsUnits =>
      isEnglish ? 'Units of measurement' : 'Единицы измерения';
  String get settingsUnitsTitle =>
      isEnglish ? 'Choose units' : 'Выберите единицы измерения';
  String get settingsRangeLimits =>
      isEnglish ? 'Range boundaries' : 'Границы диапазонов';
  String get settingsConfigure => isEnglish ? 'Configure' : 'Настроить';
  String get settingsCalibrations =>
      isEnglish ? 'Calibration settings' : 'Настройка калибровок';
  String get settingsZincDetector =>
      isEnglish ? 'Zinc coating detector' : 'Детектор оцинковки';
  String get settingsMagneticDetector =>
      isEnglish ? 'Magnetic filler detector' : 'Детектор магнитной шпатлевки';
  String get settingsHints =>
      isEnglish ? 'Measurement rules' : 'Правила измерения';
  String get settingsGaugeInfo =>
      isEnglish ? 'Gauge information' : 'Информация о толщиномере';
  String get settingsAppInfo =>
      isEnglish ? 'App information' : 'Информация о приложении';
  String get settingsSupport =>
      isEnglish ? 'Technical support' : 'Техническая поддержка';
  String get settingsDebug =>
      isEnglish ? 'Debug information' : 'Отладочная информация';
  String get settingsReportTemplateCard =>
      isEnglish ? 'Report template' : 'Настройки отчетов';
  String get settingsManualCard =>
      isEnglish ? 'User\nmanual' : 'Руководство\nпользователя';
  String get settingsAnimationSpeed =>
      isEnglish ? 'Animation speed' : 'Скорость анимации';
  String get settingsBuyGauge =>
      isEnglish ? 'Buy a thickness gauge' : 'Купить толщиномер';
  String get settingsThicknessTable =>
      isEnglish ? 'Thickness table' : 'Таблица толщин';
  String get languageRussian => isEnglish ? 'Russian' : 'Русский';
  String get languageEnglish => 'English';
  String get themeLight => isEnglish ? 'Light' : 'Светлая';
  String get themeDark => isEnglish ? 'Dark' : 'Темная';
  String get unitMkm => isEnglish ? 'MKM' : 'МКМ';
  String get unitMm => 'MM';

  String get rangeListTitle =>
      isEnglish ? 'RANGE SETUP' : 'НАСТРОЙКА ДИАПАЗОНОВ';
  String get rangeListInfo => isEnglish
      ? 'Adjust range boundaries, assign colors and message text'
      : 'Настройте границы, назначьте цвета и текст сообщений';
  String get rangeCreateTitle =>
      isEnglish ? 'CREATE RANGE' : 'СОЗДАНИЕ ДИАПАЗОНА';
  String get rangeEditTitle =>
      isEnglish ? 'RANGE SETUP' : 'НАСТРОЙКА ДИАПАЗОНА';
  String get rangeEditorInfo => isEnglish
      ? 'Choose min/max thickness, color and message. Ranges must not overlap.'
      : 'Выберите минимальную и максимальную толщину, цвет и текст сообщения. Диапазоны не должны пересекаться.';
  String get rangeStart =>
      isEnglish ? 'Range start, mkm' : 'Начало диапазона, мкм';
  String get rangeEnd => isEnglish ? 'Range end, mkm' : 'Конец диапазона, мкм';
  String get rangeMessage => isEnglish ? 'Message text' : 'Текст сообщения';
  String get rangeMessageColor =>
      isEnglish ? 'Message color' : 'Цвет сообщения';
  String get rangeEnabled => isEnglish ? 'Use range' : 'Использовать диапазон';
  String get save => isEnglish ? 'SAVE' : 'СОХРАНИТЬ';
  String get add => isEnglish ? 'ADD' : 'ДОБАВИТЬ';
  String get cancel => isEnglish ? 'CANCEL' : 'ОТМЕНА';
  String get ok => 'OK';
  String get chooseColor => isEnglish ? 'Choose color' : 'Выбрать цвет';

  String get archiveTitle => isEnglish ? 'REPORT ARCHIVE' : 'АРХИВ ОТЧЕТОВ';
  String get archiveEmpty =>
      isEnglish ? 'No reports yet' : 'Отчеты пока не созданы';
  String get archiveEmptyHint => isEnglish
      ? 'Create a report on the Report tab and it will appear here.'
      : 'Создайте отчет на вкладке "Отчет", и он появится здесь.';
  String get archiveCreated => isEnglish ? 'Created' : 'Создан';
  String get archiveMeasurements => isEnglish ? 'Measurements' : 'Измерений';

  String get reportTitle => isEnglish ? 'REPORT' : 'ОТЧЕТ';
  String get reportSubtitle => isEnglish
      ? 'Prepare vehicle inspection before measuring'
      : 'Подготовьте осмотр автомобиля перед измерением';
  String get reportBrand => isEnglish ? 'Brand' : 'Марка';
  String get reportModel => isEnglish ? 'Model' : 'Модель';
  String get reportBody => isEnglish ? 'Car body' : 'Тип кузова';
  String get reportCompany => isEnglish ? 'Company' : 'Компания';
  String get reportExpert => isEnglish ? 'Expert' : 'Эксперт';
  String get reportNotSelected => isEnglish ? 'Not selected' : 'Не выбрано';
  String get reportSearchBrand => isEnglish ? 'Search brand' : 'Поиск марки';
  String get reportSearchModel => isEnglish ? 'Search model' : 'Поиск модели';
  String get reportStart => isEnglish ? 'START MEASURING' : 'НАЧАТЬ ИЗМЕРЕНИЕ';
  String get reportDraftReady =>
      isEnglish ? 'Inspection card is ready' : 'Карточка осмотра готова';
  String get reportDraftHint => isEnglish
      ? 'Select all fields to create a report and start measuring.'
      : 'Выберите все поля, чтобы создать отчет и начать измерение.';
  String get reportConnectDevice => isEnglish
      ? 'Connect thickness gauge first'
      : 'Сначала подключите толщиномер';
  String get reportCreatedMessage => isEnglish
      ? 'Report created and measurement session started.'
      : 'Отчет создан, сессия измерения запущена.';

  String get homeAuto => isEnglish ? 'AUTO' : 'АВТО';
  String get homeMetalType => isEnglish ? 'METAL TYPE' : 'ТИП МЕТАЛЛА';
  String get homeUnitMkm => isEnglish ? 'MKM' : 'МКМ';
  String get homeDisconnected =>
      isEnglish ? 'THICKNESS GAUGE NOT CONNECTED' : 'ТОЛЩИНОМЕР НЕ ПОДКЛЮЧЕН';
  String get homeConnect => isEnglish ? 'CONNECT' : 'ПОДКЛЮЧИТЬ';
  String get homeHowToConnect => isEnglish
      ? 'How to connect the thickness gauge'
      : 'Как подключить толщиномер';
  String get homeConnectStep1 => isEnglish
      ? 'Turn on the thickness gauge and Bluetooth on your smartphone.'
      : 'Включите толщиномер и Bluetooth на смартфоне.';
  String get homeConnectStep2 => isEnglish
      ? 'Open the app and tap the connect button.'
      : 'Откройте приложение и нажмите кнопку подключения.';
  String get homeConnectStep3 => isEnglish
      ? 'Allow Bluetooth permissions if the system requests them.'
      : 'Разрешите доступ к Bluetooth, если система этого потребует.';
  String get homeInRange => isEnglish
      ? 'VALUE IS NORMAL, FACTORY PAINT'
      : 'ПОКАЗАТЕЛЬ В НОРМЕ, ПОКРЫТИЕ ЗАВОДСКОЕ';
  String get homeCritical => isEnglish
      ? 'CRITICAL EXCESS, FILLER OR REPAIR POSSIBLE'
      : 'КРИТИЧЕСКОЕ ПРЕВЫШЕНИЕ, ВОЗМОЖНЫ ШПАТЛЕВКА И РЕМОНТ';
  String get homeWarning => isEnglish
      ? 'THICKNESS ABOVE NORMAL, TWO PAINT LAYERS'
      : 'ТОЛЩИНА ВЫШЕ НОРМЫ, ДВА СЛОЯ КРАСКИ';
  String get homeMetalBlackZinc =>
      isEnglish ? 'BLACK METAL + ZINC' : 'ЧЕРНЫЙ МЕТАЛЛ + ЦИНК';
  String get homeMetalBlack => isEnglish ? 'BLACK METAL' : 'ЧЕРНЫЙ МЕТАЛЛ';
  String get homeMetalColor =>
      isEnglish ? 'NON-FERROUS METAL' : 'ЦВЕТНОЙ МЕТАЛЛ';
  String get homeMagneticFiller =>
      isEnglish ? 'MAGNETIC FILLER' : 'МАГНИТНАЯ ШПАТЛЕВКА';
  String get homeNoMeasurements =>
      isEnglish ? 'No measurements yet' : 'Измерений пока нет';
  String get homeNoMeasurementsHint => isEnglish
      ? 'Create a report and start measuring to fill the list.'
      : 'Создайте отчет и начните измерение, чтобы заполнить список.';
  String get homeStatistics => isEnglish ? 'Statistics' : 'Статистика';
  String get homeMinimum => isEnglish ? 'Minimum' : 'Минимум';
  String get homeMaximum => isEnglish ? 'Maximum' : 'Максимум';
  String get homeAverage => isEnglish ? 'Average' : 'Среднее';
  String get homeMeasurementsCount => isEnglish ? 'Measurements' : 'Измерений';
  String get homeComparisonMode =>
      isEnglish ? 'Comparison mode' : 'Режим сравнения';
  String get homeConnectedTo => isEnglish ? 'Connected to' : 'Подключено к';

  String get rangeTooThin =>
      isEnglish ? 'Paint layer is too thin' : 'Слишком тонкий слой краски';
  String get rangeOriginal =>
      isEnglish ? 'Original paint layer' : 'Оригинальный слой краски';
  String get rangeSecondLayer =>
      isEnglish ? 'Second paint layer' : 'Второй слой краски';
  String get rangeThinFiller =>
      isEnglish ? 'Thin filler layer' : 'Тонкий слой шпатлевки';
  String get rangeThickFiller =>
      isEnglish ? 'Thick filler layer' : 'Толстый слой шпатлевки';
  String get rangeVeryThickFiller => isEnglish
      ? 'Filler layer is too thick'
      : 'Слишком толстый слой шпатлевки';

  // Report detail / edit / export
  String get reportNoteLabel => isEnglish ? 'Note' : 'Примечание';
  String get reportNoteHint =>
      isEnglish ? 'Optional note' : 'Примечание (необязательно)';
  String get reportExportPdf => isEnglish ? 'Export PDF' : 'Экспорт PDF';
  String get reportExportTxt => isEnglish ? 'Export TXT' : 'Экспорт TXT';
  String get reportDeleteAction =>
      isEnglish ? 'Delete report' : 'Удалить отчет';
  String get reportDeleteConfirm =>
      isEnglish ? 'Delete this report?' : 'Удалить этот отчет?';
  String get reportDeleteHint => isEnglish
      ? 'This action cannot be undone.'
      : 'Это действие нельзя отменить.';
  String get reportEditMeta =>
      isEnglish ? 'Edit report' : 'Редактировать отчет';
  String get reportNameField => isEnglish ? 'Report name' : 'Название отчета';
  String get reportColorField => isEnglish ? 'Color' : 'Цвет';
  String get reportMileageField => isEnglish ? 'Mileage' : 'Пробег';
  String get reportPlateField => isEnglish ? 'Plate' : 'Гос. номер';
  String get reportYearField => isEnglish ? 'Year' : 'Год выпуска';
  String get reportPhoneField => isEnglish ? 'Phone' : 'Телефон';
  String get reportOwnerField => isEnglish ? 'Owner' : 'Владелец';
  String get reportCommentField => isEnglish ? 'Comment' : 'Комментарий';

  // PDF strings
  String get pdfReport => isEnglish ? 'REPORT' : 'ОТЧЕТ';
  String get pdfCompany => isEnglish ? 'Company' : 'Компания';
  String get pdfCarData => isEnglish ? 'Car data' : 'Данные об автомобиле';
  String get pdfOwnerInfo =>
      isEnglish ? 'Owner information' : 'Информация о владельце';
  String get pdfDetailedMeasurements =>
      isEnglish ? 'Detailed measurements' : 'Подробные измерения';
  String get pdfBrand => isEnglish ? 'Brand' : 'Марка';
  String get pdfModel => isEnglish ? 'Model' : 'Модель';
  String get pdfBodyType => isEnglish ? 'Body type' : 'Тип кузова';
  String get pdfColor => isEnglish ? 'Color' : 'Цвет';
  String get pdfYear => isEnglish ? 'Year' : 'Год';
  String get pdfMileage => isEnglish ? 'Mileage' : 'Пробег';
  String get pdfPlate => isEnglish ? 'Plate' : 'Гос. номер';
  String get pdfPhone => isEnglish ? 'Phone' : 'Телефон';
  String get pdfOwnerName => isEnglish ? 'Name' : 'Имя';
  String get pdfThickness => isEnglish ? 'Thickness' : 'Толщина';
  String get pdfUnitMkm => isEnglish ? 'MKM' : 'МКМ';
  String get pdfMetalType => isEnglish ? 'Metal type' : 'Тип металла';
  String get pdfNotes => isEnglish ? 'Notes' : 'Примечания';
  String get pdfPageNum => isEnglish ? 'Page' : 'Страница';
  String get pdfReportCreated => isEnglish ? 'Report created' : 'Отчет создан';
  String get pdfExpert => isEnglish ? 'Expert' : 'Эксперт';
  String get pdfDeviceName => isEnglish ? 'Device name' : 'Название устройства';
  String get pdfSerialNumber => isEnglish ? 'Serial number' : 'Серийный номер';
  String get pdfFe => isEnglish ? 'FE (ferrous metal)' : 'FE (чёрный металл)';
  String get pdfNfe =>
      isEnglish ? 'NFE (non-ferrous metal)' : 'NFE (цветной металл)';
  String get pdfZn => isEnglish ? 'ZN (galvanized)' : 'ZN (оцинкованный)';
  String get pdfPutty =>
      isEnglish ? 'Putty / filler detected' : 'Обнаружена шпатлевка';
}

ThemeData buildAppTheme(AppThemeVariant variant) {
  final bool isDark = variant == AppThemeVariant.dark;
  final ColorScheme scheme = isDark
      ? const ColorScheme.dark(
          primary: Color(0xFFF5F7FA),
          secondary: Color(0xFFFFD200),
          surface: Color(0xFF121418),
          onSurface: Color(0xFFF5F7FA),
        )
      : const ColorScheme.light(
          primary: Color(0xFF111111),
          secondary: Color(0xFFFFD200),
          surface: Colors.white,
          onSurface: Color(0xFF111111),
        );

  return ThemeData(
    brightness: isDark ? Brightness.dark : Brightness.light,
    colorScheme: scheme,
    scaffoldBackgroundColor: scheme.surface,
    canvasColor: scheme.surface,
    appBarTheme: AppBarTheme(
      backgroundColor: scheme.surface,
      foregroundColor: scheme.onSurface,
      elevation: 0,
    ),
    bottomNavigationBarTheme: BottomNavigationBarThemeData(
      backgroundColor: scheme.surface,
      selectedItemColor: scheme.onSurface,
      unselectedItemColor: isDark
          ? const Color(0xFF7F8792)
          : const Color(0xFFA7B2BE),
    ),
    dividerColor: isDark ? const Color(0xFF2A3038) : const Color(0xFFE1E6EF),
  );
}
