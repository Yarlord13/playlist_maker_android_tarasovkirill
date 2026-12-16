# Playlist Maker

Учебное Android-приложение для поиска музыки и составления плейлистов. Проект выполнен
к промежуточному ревью: реализованы спринты 3–6 курса Android-разработчика Яндекс Практикума.

## Возможности

- Главный экран со светлой темой и меню разделов: «Поиск», «Плейлисты», «Избранное», «Настройки».
- Навигация между экранами на Navigation Compose (`PlaylistHost`, `NavHost`, `Screen`).
- Экран поиска: поле с подсказкой «Поиск», иконки поиска и очистки, состояния `Initial`,
  `Searching`, `Success`, `Fail`, индикатор загрузки, список результатов и сообщения для пустой
  выдачи и ошибки связи.
- Поиск выполняется по эмулятору сервера `Storage` без учёта регистра — по названию трека и
  исполнителю. Запрос имитирует сетевую задержку 1 секунда.
- Экран настроек: «Поделиться приложением» (системный диалог отправки), «Написать разработчикам»
  (почтовый клиент с заполненными получателем, темой и телом письма), «Пользовательское
  соглашение» (браузер). Все тексты вынесены в `strings.xml`.
- Светлая тема зафиксирована: приложение не переключается на тёмную даже при тёмной теме системы.

Пункты «Плейлисты» и «Избранное» на главном экране уже присутствуют по макету и открывают экраны-
заглушки. Их функциональность относится к следующим спринтам и в текущем объёме не реализуется.

## Архитектура

Проект разделён на слои; UI не обращается к `data` напрямую.

```
app/src/main/java/com/tacomo/playlist_maker_android_tarasovkirill/
├── PlaylistMakerApplication.kt        — запуск Koin
├── MainActivity.kt                    — единственная Activity, получает SearchViewModel из Koin
├── data/
│   ├── dto/                           — Response, TrackDto, запрос и ответ поиска
│   ├── network/                       — NetworkClient, RetrofitNetworkClient, Storage
│   ├── repository/                    — TracksRepositoryImpl
│   └── di/                            — RepositoryModule
├── domain/
│   ├── api/                           — TracksRepository
│   └── model/                         — Track
├── di/                                — ViewModelModule
└── ui/
    ├── common/                        — PlaylistTopBar, ScreenScaffold, TrackListItem, форматирование
    ├── main/                          — MainScreen
    ├── navigation/                    — Screen, PlaylistHost
    ├── search/                        — SearchField, SearchScreen, SearchState, SearchViewModel
    ├── settings/                      — SettingsScreen, SettingsActionItem
    └── theme/                         — светлая цветовая схема, типографика, системные панели
```

- MVVM: `SearchViewModel` хранит `StateFlow<SearchState>`, поиск запускается в `viewModelScope`
  на `Dispatchers.IO`; при очистке или повторном запросе предыдущая задача отменяется.
- Зависимости предоставляет Koin: `Storage`, `NetworkClient`, `TracksRepository`, `SearchViewModel`.
- Длительность трека форматируется в `mm:ss`.

## Стек

| Компонент | Версия |
|---|---|
| Kotlin | 2.2.10 |
| Android Gradle Plugin | 9.2.1 |
| Gradle | 9.4.1 |
| Compose BOM | 2026.02.01 |
| Navigation Compose | 2.10.2 |
| Koin | 4.2.2 |
| Kotlin Coroutines | 1.10.2 |
| AndroidX Lifecycle | 2.9.4 |

`compileSdk = 37`, `targetSdk = 36`, `minSdk = 29`.

## Сборка и запуск

Требования:

- Android Studio с установленным Android SDK Platform 37 и Build-Tools 36.1.0;
- JDK 21 (подходит JetBrains Runtime из состава Android Studio).

1. Откройте папку `PlaylistApp` в Android Studio и дождитесь синхронизации Gradle.
   Путь к SDK Android Studio подставит в `local.properties` сам.
2. Соберите debug-сборку из терминала в корне проекта:

   ```powershell
   # Windows (JDK 21 из Android Studio)
   $env:JAVA_HOME = 'C:\Program Files\Android\Android Studio\jbr'
   .\gradlew.bat :app:assembleDebug
   ```

   ```bash
   # Linux / macOS
   ./gradlew :app:assembleDebug
   ```

3. APK появится в `app/build/outputs/apk/debug/app-debug.apk`. Установка на устройство или эмулятор:

   ```bash
   adb install -r app/build/outputs/apk/debug/app-debug.apk
   ```

## Проверки

```powershell
.\gradlew.bat :app:testDebugUnitTest   # 22 юнит-теста
.\gradlew.bat :app:lintDebug          # Android Lint
.\gradlew.bat :app:assembleDebug      # сборка APK
```

Тестами покрыты эмулятор сервера, сетевой клиент, репозиторий, `SearchViewModel` и форматирование
длительности треков.

## Работа с Git

- `main` — основная ветка; разработка ведётся в ветках `feature/sprint-03` … `feature/sprint-06`.
- Каждая ветка спринта влита в `main` отдельным merge-коммитом (PR #1–#4).
- `review-midterm` — ветка, созданная от первого коммита для промежуточного ревью.
