# OSINT Search

Android-приложение для OSINT-поиска по тексту: автоматическое обнаружение сущностей (телефон, email, Telegram, ФИО, пароль, авто, кадастр, крипто, IP/домен, ИНН/СНИЛС, логин) и параллельный поиск по источникам (соцсети, базы утечек, публичные реестры). Экспорт отчётов в HTML и PDF.

## Стек
Kotlin · Coroutines · Room · Retrofit · OkHttp · iText7 · MVVM · ViewBinding

## Структура
- `app/src/main/java/com/jb/osintsearch/model` — модели (EntityType, SearchModels)
- `detector/` — детекторы сущностей + AutoDetector (агрегатор)
- `search/` — SearchEngine, DatabaseConnector, LeakedDatabaseSearch, SocialSearch, FaceSearchEngine, ApiConfig
- `export/` — HtmlExporter, PdfExporter
- `ui/` — SearchViewModel, ResultAdapter, FaceResultAdapter
- `database/` — AppDatabase (Room), SearchHistoryDao, SearchHistory

## Сборка
```
./gradlew assembleRelease
```
APK: `app/build/outputs/apk/release/app-release.apk`

## Настройка API
Ключи и URL источников — в `search/ApiConfig.kt`. Пустые ключи отключают соответствующий источник.

## Параметры
- minSdk 26 (Android 8.0), targetSdk 34 (Android 14)
- Тёмная тема, адаптивная вёрстка