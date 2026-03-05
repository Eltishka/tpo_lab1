###Часть 2
1. Структура модели
- Объектная модель:
  - Класс BinarySearchTree — реализация бинарного дерева поиска (BST) с целочисленными ключами.
  - Внутренняя структура: каждый узел хранит ключ и ссылки на левого/правого потомка по обычным правилам BST (левые < узел < правые).
- Поддерживаемые операции:
  - insert(key): вставка нового ключа; дубликаты не вставляются.
  - search(key): поиск ключа, возвращает boolean.
  - delete(key): удаление ключа, корректно обрабатывает случаи:
    - удаление листа;
    - удаление узла с одним потомком (левым или правым);
    - удаление узла с двумя потомками (замена на inorder‑преемника — минимальный в правом поддереве).
  - Траверсалы:
    - inorder(): возвращает ключи в порядке возрастания.
    - preorder(): корень, левое, правое.
    - postorder(): левое, правое, корень.
  - Вспомогательные:
    - isEmpty(): проверка пустоты дерева.
    - enableTracing(boolean): включает/выключает трассировку.
    - getTraceLog(): возвращает накопленные события трассировки.
    - clearTraceLog(): очищает лог трассировки.
- Трассировка:
  - Модель пишет в лог детальные шаги выполнения вставки/поиска/удаления. Примеры событий:
    - Вставка: INSERT_START, INSERT_REC_ENTER, INSERT_NULL_NODE, INSERT_GO_LEFT, INSERT_GO_RIGHT, INSERT_DUPLICATE, INSERT_REC_EXIT, INSERT_END.
    - Поиск: SEARCH_START, SEARCH_REC_ENTER, SEARCH_NULL_NODE, SEARCH_GO_LEFT, SEARCH_GO_RIGHT, SEARCH_FOUND, SEARCH_END.
    - Удаление: DELETE_NODE_FOUND, DELETE_NULL_NODE, DELETE_NO_LEFT_CHILD, DELETE_NO_RIGHT_CHILD, DELETE_TWO_CHILDREN, DELETE_REPLACE_WITH_MIN.
  - Эти события используются тестами для проверки корректности логики переходов и граничных случаев.
- Инварианты:
  - Inorder‑обход всегда выдает отсортированную по возрастанию последовательность.
  - Вставка дубликата не меняет дерево.
  - После удаления ключ отсутствует в дереве, остальная структура корректна.

2. Базовое описание тестов
- Общие принципы:
  - Тесты оформлены в стиле given | when | then.
  - Часть тестов параметризована с использованием JUnit 5 ParameterizedTest + MethodSource.
  - Для детерминизма используется Random с фиксированным seed (42).
  - Проверяются как структурная корректность (поиск/обходы/состав множеств), так и корректность трассировки (содержимое trace‑лога).

- Параметризованные группы:
  1) Вставка сбалансированной последовательности
     - Метод: givenBalancedInsertSequence_whenInsert_thenTraceContainsCorrectDirectionsAndNoFalseDuplicates
     - Параметры: разные арифметические прогрессии (start, step, count).
     - Проверки:
       - Есть INSERT_NULL_NODE для корня.
       - Есть корректные направления INSERT_GO_LEFT и INSERT_GO_RIGHT при вставках.
       - Нет ложного INSERT_DUPLICATE.
  2) Inorder‑обход
     - Метод: givenBalancedTree_whenInorderTraversal_thenResultIsSortedAscending
     - Параметры: разные размеры входного набора [1, 5, 10, 15, 20].
     - Проверка: результат inorder совпадает с отсортированным исходным списком.
  3) Вставка дубликата
     - Метод: givenTreeWithExistingKey_whenInsertDuplicate_thenTraceContainsDuplicateAndTreeUnchanged
     - Параметры: разные прогрессии и индекс дубликата.
     - Проверки: есть INSERT_DUPLICATE и inorder до/после совпадают.
  4) Поиск в восходящей (право‑скошенной) последовательности
     - Метод: givenAscendingInsertOrder_whenSearchLargest_thenAllStepsGoRightAndNoLeftTurns
     - Параметры: разные прогрессии.
     - Проверки: в логе только SEARCH_GO_RIGHT на всём пути к максимуму, есть SEARCH_FOUND, нет SEARCH_GO_LEFT.
  5) Поиск в нисходящей (лево‑скошенной) последовательности
     - Метод: givenDescendingInsertOrder_whenSearchSmallest_thenAllStepsGoLeftAndNoRightTurns
     - Параметры: разные прогрессии.
     - Проверки: в логе только SEARCH_GO_LEFT на всём пути к минимуму, есть SEARCH_FOUND, нет SEARCH_GO_RIGHT.
  6) Множественные удаления
     - Метод: givenLargeTree_whenMultipleDeletes_thenInorderReflectsAllRemovals
     - Параметры: (totalKeys, deleteCount, границы генерации).
     - Проверка: inorder после серии удалений равен множеству исходных без удаленных.

- Непараметризованные тесты:
  - Поиск существующего и несуществующего ключа в маленьком дереве
    - givenTreeWithThreeNodes_whenSearchExistingAndMissing_thenFoundReturnsTrueAndMissingReturnsFalse
    - Проверяет корректное ветвление и события SEARCH_FOUND/SEARCH_NULL_NODE.
  - Удаление узла с двумя детьми
    - givenBalancedTree_whenDeleteNodeWithTwoChildren_thenReplacedWithInorderSuccessorAndTreeRemainsCorrect
    - Проверяет DELETE_TWO_CHILDREN и замену на inorder‑преемника (DELETE_REPLACE_WITH_MIN).
  - Полный сценарий трассировки вставки в пустое дерево
    - givenEmptyTree_whenInsertSingleElement_thenFullTraceMatchesExpectedSequence
    - Сшивает точную последовательность событий вставки.
  - Поиск в пустом дереве
    - givenEmptyTree_whenSearchAnyKey_thenReturnsFalseAndTraceShowsNullNode
    - Точная последовательность SEARCH_* событий.
  - Удаление листа
    - givenTreeWithLeafNode_whenDeleteLeaf_thenLeafRemovedAndOtherNodesPreserved
    - Проверяет DELETE_NO_LEFT_CHILD и сохранность остальных узлов.
  - Удаление узла с единственным левым ребенком
    - givenLeftSkewedSubtree_whenDeleteNodeWithOnlyLeftChild_thenChildReplacesDeletedNode
    - Проверяет DELETE_NO_RIGHT_CHILD и корректный inorder.
  - Удаление узла с единственным правым ребенком
    - givenRightSkewedSubtree_whenDeleteNodeWithOnlyRightChild_thenChildReplacesDeletedNode
    - Проверяет DELETE_NO_LEFT_CHILD и корректный inorder.
  - Удаление корня в одноузловом дереве
    - givenSingleElementTree_whenDeleteRoot_thenTreeBecomesEmpty
    - Проверяет, что дерево пусто и лог содержит нужные события.
  - Пред- и пост‑обход в дереве из трёх узлов
    - givenTreeWithRootAndTwoChildren_whenPreorderAndPostorder_thenOrdersMatchExpected
    - Сверяет ожидаемые последовательности обходов.
  - Удаление отсутствующего ключа
    - givenTree_whenDeleteNonExistentKey_thenTraceShowsNullNodeAndTreeUnchanged
    - Проверяет DELETE_NULL_NODE и неизменность inorder.

3. Пояснение по параметризации
- Используется JUnit 5:
  - @ParameterizedTest и @MethodSource для подачи набора кейсов.
  - Источники: либо Stream<Arguments> (здесь — Stream<CustomCase> и Stream<Integer>).
- Для улучшения читаемости отчетов CI можно:
  - Перейти на Stream<Arguments> и добавить @ParameterizedTest(name = "...") с шаблоном имени.
  - Либо переопределить toString() в классах кейсов.

4. Среда выполнения
- Gradle, Kotlin DSL (build.gradle.kts).
- Зависимости:
  - org.junit.jupiter:junit-jupiter
  - org.junit.jupiter:junit-jupiter-params
  - junit-bom синхронизирует версии.
- Тесты помечены useJUnitPlatform().