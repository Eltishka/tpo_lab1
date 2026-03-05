Отчет по структуре модели и базовое описание тестов

1) Алгоритм
arcsin(x) ≈ ∑(i=0..n) [ C_i · x^(2i+1) ], где
C_i = (2i)! / (4^i · (i!)^2 · (2i + 1))

Реализация:
- run(x): суммирует члены ряда от i = 0 до n
- calculateKoef(i): вычисляет коэффициент C_i через факториалы
- factorial(long n): вычисляет n!

2) Базовое описание тестов
Тесты написаны на JUnit 5, используют параметризацию и стиль Given|When|Then в комментариях. Проверяются функциональные свойства, доменные ограничения и численная точность с опорой на эталонные данные.

2.1) Общие настройки
- Файл данных: src/test/resources/bradis.csv (две колонки: x, ожидаемое значение arcsin(x)); строки загружаются аннотацией @CsvFileSource(resources = "/bradis.csv", numLinesToSkip = 1)
- Диапазоны для параметризации:
  - n ∈ [1, 10]
  - x сканируется по шагу 0.001 на отрезке (-1, 0] и далее фильтруется под нужные сценарии
- Допустимая ошибка: eps = csvError + seriesError
  - csvError = 1e-4 — допуск на табличные значения
  - seriesError = |x|^(2n+1) / sqrt(1 - x^2) — оценка остаточного члена для ряда arcsin

2.2) Перечень тестов и поведение (Given|When|Then)
- Имя: givenXLessThanZero_whenRun_thenEqualsToMinusRunOfMinusX
  - Уровень: property-based на сетке значений (параметризованный)
  - Given: создан экземпляр Arcsin(n) при n ∈ [1,10]; x < 0
  - When: вычислены y = run(x) и y' = run(-x)
  - Then: y = -y' (нечетность функции arcsin)
- Имя: givenXEqualsZero_whenRun_thenEqualsZero
  - Уровень: параметризованный по n
  - Given: Arcsin(n), x = 0
  - When: вычислен y = run(0)
  - Then: y = 0
- Имя: givenMaxN_whenArcsinX_thenCorrectValue
  - Уровень: параметризованный по данным из bradis.csv
  - Given: Arcsin(MAX_N = 10)
  - When: вычислен y = run(x) для значений x из CSV
  - Then: |y - expected| ≤ epsFor(x, 10)
- Имя: givenMinN_whenArcsinX_thenCorrectValue
  - Уровень: параметризованный по данным из bradis.csv
  - Given: Arcsin(MIN_N = 1)
  - When: вычислен y = run(x)
  - Then: |y - expected| ≤ epsFor(x, 1)
- Имя: givenNLessThanOne_whenRun_thenThrowsException
  - Уровень: негативный тест на валидацию конструктора
  - Given: n = Integer.MIN_VALUE
  - When: создается new Arcsin(n)
  - Then: выбрасывается IllegalArgumentException
- Имя: givenOutOfBoundX_whenRun_thenThrowsException
  - Уровень: негативный тест на домен аргумента
  - Given: n = 1, x = Integer.MAX_VALUE (явно вне (-1,1))
  - When: вызов run(x)
  - Then: выбрасывается IllegalArgumentException