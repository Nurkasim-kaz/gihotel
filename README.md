# Citrus Hotel — Android SQLite Guest Registry (Lab 8)

Простое учебное Android-приложение на **Java + XML + SQLite** для учёта номеров и регистрации гостей в отеле в зелёно-лаймовой цитрусовой теме.

## Возможности
- Просмотр всех номеров отеля с мгновенной сводкой: **Свободно**, **В броне**, **Гости сейчас**.
- Фильтрация номеров по статусу (`Все`, `Свободные`, `Бронь`, `Гости`) и поиск по имени гостя, телефону или номеру комнаты.
- Бронирование свободного номера, заселение (Check-in), отмена брони, выселение (Check-out) и добавление нового номера (`+ Номер`).
- Локальная база данных **SQLite** (`HotelDbHelper`, миграция схемы `v1 → v2` без потери данных гостей).
- Полный цикл выпуска мобильного приложения по лабораторной работе №8: SemVer (`v0.1.0` → `v1.2.1`), 3 варианта сборки (`debug`, `staging`, `release`), R8-оптимизация, подпись APK и AAB, GitHub Actions CI/CD, воспроизведение сбоя `1.2.0` + деобфускация через R8 `retrace` + хотфикс `1.2.1`.

## Ссылки
- **Репозиторий:** https://github.com/Nurkasim-kaz/citrus-hotel-lab8
- **Релиз APK (v1.2.1):** https://github.com/Nurkasim-kaz/citrus-hotel-lab8/releases/tag/v1.2.1
- **Политика конфиденциальности:** [PRIVACY.md](PRIVACY.md)
- **История изменений:** [CHANGELOG.md](CHANGELOG.md)
- **Релизная документация и CI/CD:** [docs/RELEASE.md](docs/RELEASE.md)

## Быстрый запуск в Android Studio
1. Распакуй `CitrusHotel-source.zip` (папка `Hotel`).
2. Открой папку `Hotel` в Android Studio (JDK 11+, Android SDK 37, minSdk 32).
3. Выполни тесты и сборку:
   ```bash
   ./gradlew lintDebug testDebugUnitTest assembleDebug
   ```
