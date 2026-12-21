# Руководство программиста

## 1. Архитектура проекта
Проект разделен на три слоя:
- **UI (`src/ui`):** Экранные формы (`MainScreen.kt`), связывающие интерфейс с логикой.
- **Бизнес-логика (`src/logic`, `src/models`):** Модели данных (`Operation`, `Limit`) и сервисы (`LimitService`, `ReportService`).
- **Данные (`src/data`):** Работа с SQLite (`DatabaseHelper`, `OperationRepository`) и экспорт в CSV (`ReportExporter`).

## 2. Сборка и запуск
Для сборки проекта используется среда разработки Android Studio (Gradle). 
Команда сборки в терминале: `./gradlew assembleDebug`.
Запуск тестов: `./gradlew test`.

## 3. Тестирование
Для тестирования бизнес-логики (проверки лимитов) используются Unit-тесты, расположенные в папке `src/tests` (`LimitServiceTest.kt`).