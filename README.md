# RowColDemo — лабораторная работа №2 (часть 2): Row и Column

Учебное приложение, демонстрирующее компоновку интерфейса в Jetpack Compose с помощью контейнеров `Row` и `Column`. Каждый новый дизайн зафиксирован отдельным коммитом.

## Задание

Создать проект **RowColDemo** и выполнить действия по теме «Row and Column»: изучить вертикальное и горизонтальное расположение, выравнивание, распределение свободного пространства и вложенные контейнеры. После каждого нового дизайна сделать коммит.

## Что реализовано

`MainScreen` — прокручиваемый `LazyColumn` из карточек `DemoCard` с шестью дизайнами:

| № | Файл | Что демонстрирует |
|---|------|-------------------|
| 1 | `demos/SimpleColumnDemo.kt` | `Column` с тремя блоками и `verticalArrangement = Arrangement.spacedBy(8.dp)` |
| 2 | `demos/SimpleRowDemo.kt` | `Row` с тремя блоками одинаковой ширины (`weight(1f)`) |
| 3 | `demos/ArrangementDemo.kt` | `horizontalArrangement` у `Row`: `Start`, `Center`, `End`, `SpaceBetween`, `SpaceEvenly`, `SpaceAround` |
| 4 | `demos/AlignmentDemo.kt` | `horizontalAlignment` у `Column` (`Start`, `CenterHorizontally`, `End`) и `align` у элементов `Row` (`Top`, `CenterVertically`, `Bottom`) |
| 5 | `demos/WeightDemo.kt` | распределение ширины `Row` в пропорции `1f : 2f : 1f` |
| 6 | `demos/NestedLayoutDemo.kt` | итоговый дизайн: вложенные `Row` и `Column`, `Spacer`, `weight(1f)`, `HorizontalDivider`, выравнивание и фон со скруглёнными углами — карточка товара |

- `DemoCard.kt` — общий компонент карточки.
- `MainActivity.kt` — `ScreenSetup`, `MainScreen` и `MainScreenPreview`.

## Как переключаться между коммитами

```bash
git log --oneline
git checkout <хэш_коммита>
git checkout main
```

## Технологии

Kotlin 2.2.10, Jetpack Compose (BOM 2026.02.01), Material 3, Gradle 9.6.0, AGP 9.4.1, `compileSdk = 37`, `minSdk = 27`.

```bash
./gradlew assembleDebug
```

## История коммитов

- `Start project` — стартовый шаблон Empty Activity.
- `Добавлен общий компонент DemoCard...`.
- `Добавлен SimpleColumnDemo...`.
- `Добавлен SimpleRowDemo...`.
- `Добавлен ArrangementDemo...`.
- `Добавлен AlignmentDemo...`.
- `Добавлен WeightDemo...`.
- `Добавлен NestedLayoutDemo...`.
- `Убран лишний импорт weight...`.
- `Создан итоговый экран MainScreen...`.
- `Обновлён README`.
