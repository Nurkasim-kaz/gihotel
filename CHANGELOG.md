# Changelog — Citrus Hotel

## [1.2.1] - 2026-12-17
### Fixed
- Исправлена ошибка выхода за границы массива (`ArrayIndexOutOfBoundsException`) в `HotelLogic.filterTitle` при нажатии фильтра «Гости» (учебный инцидент `1.2.0`, найден через `mapping.txt` + R8 `retrace`).
- Добавлен регрессионный unit-тест `filterTitleCoversAllButtons`.
- Настроен рабочий CI workflow `.github/workflows/ci.yml` на `ubuntu-24.04` (lint, unit tests, debug APK artifact).

## [1.2.0] - 2026-12-17 (не публиковалась — учебная симуляция сбоя)
### Incident
- Воспроизведён сбой `ArrayIndexOutOfBoundsException` на фильтре «Гости» в релизной R8-сборке, снят стектрейс и выполнена деобфускация через R8 `retrace`.

## [1.1.0] - 2026-12-17
### Added
- Поиск в реальном времени по имени гостя, телефону и номеру комнаты.
- Диалог добавления нового номера (`+ Номер`).
- Миграция SQLite `v1 → v2` (добавлена колонка `note` без потери существующих гостей и броней).
- Тёмные иконки статус-бара (`windowLightStatusBar`) и выравнивание кнопок на карточке.

## [1.0.0] - 2026-12-17
### Added
- Полная база данных SQLite (`HotelDbHelper`) с 6 стартовыми номерами и статусами `FREE` / `BOOKED` / `OCCUPIED`.
- Зелёно-лаймовый дизайн со спрайтами лимона и лайма на фоне.
- Три сборки (`debug`, `staging`, `release`), R8-минификация и подпись APK/AAB.

## [0.1.0] - 2026-12-17
### Added
- Базовая модель `Room`, бизнес-логика `HotelLogic` и 6 unit-тестов (`HotelLogicTest`).
