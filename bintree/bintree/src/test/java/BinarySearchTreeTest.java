import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import task.BinarySearchTree;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class BinarySearchTreeTest {

    private BinarySearchTree bst;
    private Random random;

    @BeforeEach
    public void setUp() {
        bst = new BinarySearchTree();
        bst.enableTracing(true);
        random = new Random(42);
    }

    private List<Integer> generateUniqueRandomKeys(int count, int lowerBound, int upperBound) {
        Set<Integer> set = new LinkedHashSet<>();
        int range = upperBound - lowerBound;
        while (set.size() < count) {
            set.add(random.nextInt(range) + lowerBound);
        }
        return new ArrayList<>(set);
    }

    private List<Integer> generateAscendingKeys(int start, int step, int count) {
        return IntStream.iterate(start, i -> i + step)
                .limit(count)
                .boxed()
                .collect(Collectors.toList());
    }

    private List<Integer> generateDescendingKeys(int start, int step, int count) {
        return IntStream.iterate(start, i -> i - step)
                .limit(count)
                .boxed()
                .collect(Collectors.toList());
    }

    private List<Integer> generateBalancedInsertOrder(List<Integer> sorted) {
        List<Integer> result = new ArrayList<>();
        buildBalancedOrder(sorted, 0, sorted.size() - 1, result);
        return result;
    }

    private void buildBalancedOrder(List<Integer> sorted, int lo, int hi, List<Integer> result) {
        if (lo > hi) return;
        int mid = (lo + hi) / 2;
        result.add(sorted.get(mid));
        buildBalancedOrder(sorted, lo, mid - 1, result);
        buildBalancedOrder(sorted, mid + 1, hi, result);
    }

    private int generateKeyNotIn(Set<Integer> existing, int lowerBound, int upperBound) {
        int key;
        do {
            key = random.nextInt(upperBound - lowerBound) + lowerBound;
        } while (existing.contains(key));
        return key;
    }

    static class InsertSequenceTestCase {
        int start;
        int step;
        int count;
        int expectedRootIndex;
        int expectedFirstLeftIndex;
        int expectedFirstRightIndex;

        InsertSequenceTestCase(int start, int step, int count, int expectedRootIndex, int expectedFirstLeftIndex, int expectedFirstRightIndex) {
            this.start = start;
            this.step = step;
            this.count = count;
            this.expectedRootIndex = expectedRootIndex;
            this.expectedFirstLeftIndex = expectedFirstLeftIndex;
            this.expectedFirstRightIndex = expectedFirstRightIndex;
        }
    }

    static Stream<InsertSequenceTestCase> insertSequenceTestCases() {
        return Stream.of(
                new InsertSequenceTestCase(-30, 10, 7, 0, 1, 4),
                new InsertSequenceTestCase(-20, 5, 5, 0, 1, 3),
                new InsertSequenceTestCase(0, 15, 6, 0, 1, 3)
        );
    }

    @ParameterizedTest
    @MethodSource("insertSequenceTestCases")
    public void givenBalancedInsertSequence_whenInsert_thenTraceContainsCorrectDirectionsAndNoFalseDuplicates(InsertSequenceTestCase testCase) {
        // given
        List<Integer> sorted = generateAscendingKeys(testCase.start, testCase.step, testCase.count);
        List<Integer> insertOrder = generateBalancedInsertOrder(sorted);
        int root = insertOrder.get(testCase.expectedRootIndex);
        int firstLeft = insertOrder.get(testCase.expectedFirstLeftIndex);
        int firstRight = insertOrder.get(testCase.expectedFirstRightIndex);

        // when
        for (int key : insertOrder) {
            bst.insert(key);
        }

        // then
        List<String> actualTrace = bst.getTraceLog();
        assertTrue(actualTrace.contains("INSERT_NULL_NODE: " + root));
        assertTrue(actualTrace.contains("INSERT_GO_LEFT: " + root + ", " + firstLeft));
        assertTrue(actualTrace.contains("INSERT_GO_RIGHT: " + root + ", " + firstRight));
        assertFalse(actualTrace.contains("INSERT_DUPLICATE: " + root));
    }

    @Test
    public void givenTreeWithThreeNodes_whenSearchExistingAndMissing_thenFoundReturnsTrueAndMissingReturnsFalse() {
        // given
        List<Integer> sorted = generateAscendingKeys(-20, 20, 3);
        List<Integer> insertOrder = generateBalancedInsertOrder(sorted);
        int root = insertOrder.get(0);
        int leftChild = insertOrder.get(1);
        int missingKey = generateKeyNotIn(new HashSet<>(sorted), -100, 100);
        for (int key : insertOrder) {
            bst.insert(key);
        }
        bst.clearTraceLog();

        // when
        boolean found = bst.search(leftChild);

        // then
        assertTrue(found);
        List<String> trace = bst.getTraceLog();
        assertTrue(trace.contains("SEARCH_FOUND: " + leftChild));
        assertTrue(trace.contains("SEARCH_GO_LEFT: " + root + ", " + leftChild));

        // given
        bst.clearTraceLog();

        // when
        found = bst.search(missingKey);

        // then
        assertFalse(found);
        trace = bst.getTraceLog();
        assertTrue(trace.contains("SEARCH_NULL_NODE: " + missingKey));
    }

    @Test
    public void givenBalancedTree_whenDeleteNodeWithTwoChildren_thenReplacedWithInorderSuccessorAndTreeRemainsCorrect() {
        // given
        List<Integer> sorted = generateAscendingKeys(-30, 10, 7);
        List<Integer> insertOrder = generateBalancedInsertOrder(sorted);
        for (int key : insertOrder) {
            bst.insert(key);
        }
        int nodeToDelete = insertOrder.get(1);
        List<Integer> inorderBefore = bst.inorder();
        int successorIndex = inorderBefore.indexOf(nodeToDelete) + 1;
        int expectedSuccessor = inorderBefore.get(successorIndex);
        bst.clearTraceLog();

        // when
        bst.delete(nodeToDelete);

        // then
        List<String> trace = bst.getTraceLog();
        assertTrue(trace.contains("DELETE_NODE_FOUND: " + nodeToDelete));
        assertTrue(trace.contains("DELETE_TWO_CHILDREN: " + nodeToDelete));
        assertTrue(trace.contains("DELETE_REPLACE_WITH_MIN: " + expectedSuccessor));
        assertTrue(bst.search(expectedSuccessor));
        assertFalse(bst.search(nodeToDelete));
    }

    static Stream<Integer> inorderTraversalSizes() {
        return Stream.of(1, 5, 10, 15, 20);
    }

    @ParameterizedTest
    @MethodSource("inorderTraversalSizes")
    public void givenBalancedTree_whenInorderTraversal_thenResultIsSortedAscending(int size) {
        // given
        List<Integer> keys = generateUniqueRandomKeys(size, -100, 100);
        for (int key : keys) {
            bst.insert(key);
        }

        // when
        List<Integer> result = bst.inorder();

        // then
        List<Integer> expected = keys.stream()
                .sorted(Comparator.naturalOrder())
                .collect(Collectors.toList());
        assertEquals(expected, result);
    }

    static class DuplicateInsertTestCase {
        int start;
        int step;
        int count;
        int duplicateIndex;

        DuplicateInsertTestCase(int start, int step, int count, int duplicateIndex) {
            this.start = start;
            this.step = step;
            this.count = count;
            this.duplicateIndex = duplicateIndex;
        }
    }

    static Stream<DuplicateInsertTestCase> duplicateInsertTestCases() {
        return Stream.of(
                new DuplicateInsertTestCase(-10, 5, 3, 0),
                new DuplicateInsertTestCase(0, 10, 5, 2),
                new DuplicateInsertTestCase(-20, 8, 4, 1)
        );
    }

    @ParameterizedTest
    @MethodSource("duplicateInsertTestCases")
    public void givenTreeWithExistingKey_whenInsertDuplicate_thenTraceContainsDuplicateAndTreeUnchanged(DuplicateInsertTestCase testCase) {
        // given
        List<Integer> keys = generateAscendingKeys(testCase.start, testCase.step, testCase.count);
        int duplicateKey = keys.get(testCase.duplicateIndex);
        for (int key : keys) {
            bst.insert(key);
        }
        List<Integer> inorderBefore = bst.inorder();
        bst.clearTraceLog();

        // when
        bst.insert(duplicateKey);

        // then
        List<String> trace = bst.getTraceLog();
        assertTrue(trace.contains("INSERT_DUPLICATE: " + duplicateKey));
        assertEquals(inorderBefore, bst.inorder());
    }

    @Test
    public void givenEmptyTree_whenInsertSingleElement_thenFullTraceMatchesExpectedSequence() {
        // given
        int key = random.nextInt(200) - 100;

        // when
        bst.insert(key);

        // then
        List<String> trace = bst.getTraceLog();
        List<String> expected = Arrays.asList(
                "INSERT_START: " + key,
                "INSERT_REC_ENTER: null, " + key,
                "INSERT_NULL_NODE: " + key,
                "INSERT_REC_EXIT: " + key,
                "INSERT_END: " + key
        );
        assertEquals(expected, trace);
    }

    @Test
    public void givenEmptyTree_whenSearchAnyKey_thenReturnsFalseAndTraceShowsNullNode() {
        // given
        int key = random.nextInt(200) - 100;

        // when
        boolean result = bst.search(key);

        // then
        assertFalse(result);
        List<String> trace = bst.getTraceLog();
        List<String> expected = Arrays.asList(
                "SEARCH_START: " + key,
                "SEARCH_REC_ENTER: null, " + key,
                "SEARCH_NULL_NODE: " + key,
                "SEARCH_END: " + key + ", false"
        );
        assertEquals(expected, trace);
    }

    @Test
    public void givenTreeWithLeafNode_whenDeleteLeaf_thenLeafRemovedAndOtherNodesPreserved() {
        // given
        List<Integer> sorted = generateAscendingKeys(-20, 20, 3);
        List<Integer> insertOrder = generateBalancedInsertOrder(sorted);
        int root = insertOrder.get(0);
        int leaf = insertOrder.get(1);
        int otherChild = insertOrder.get(2);
        for (int key : insertOrder) {
            bst.insert(key);
        }
        bst.clearTraceLog();

        // when
        bst.delete(leaf);

        // then
        List<String> trace = bst.getTraceLog();
        assertTrue(trace.contains("DELETE_NODE_FOUND: " + leaf));
        assertTrue(trace.contains("DELETE_NO_LEFT_CHILD: " + leaf + ", null"));
        assertFalse(bst.search(leaf));
        assertTrue(bst.search(root));
        assertTrue(bst.search(otherChild));
    }

    @Test
    public void givenLeftSkewedSubtree_whenDeleteNodeWithOnlyLeftChild_thenChildReplacesDeletedNode() {
        // given
        List<Integer> keys = generateDescendingKeys(20, 10, 3);
        int root = keys.get(0);
        int middle = keys.get(1);
        int deepest = keys.get(2);
        for (int key : keys) {
            bst.insert(key);
        }
        bst.clearTraceLog();

        // when
        bst.delete(middle);

        // then
        List<String> trace = bst.getTraceLog();
        assertTrue(trace.contains("DELETE_NODE_FOUND: " + middle));
        assertTrue(trace.contains("DELETE_NO_RIGHT_CHILD: " + middle + ", " + deepest));
        assertEquals(Arrays.asList(deepest, root), bst.inorder());
    }

    @Test
    public void givenRightSkewedSubtree_whenDeleteNodeWithOnlyRightChild_thenChildReplacesDeletedNode() {
        // given
        List<Integer> keys = generateAscendingKeys(-30, 10, 3);
        int root = keys.get(0);
        int middle = keys.get(1);
        int deepest = keys.get(2);
        for (int key : keys) {
            bst.insert(key);
        }
        bst.clearTraceLog();

        // when
        bst.delete(middle);

        // then
        List<String> trace = bst.getTraceLog();
        assertTrue(trace.contains("DELETE_NODE_FOUND: " + middle));
        assertTrue(trace.contains("DELETE_NO_LEFT_CHILD: " + middle + ", " + deepest));
        assertEquals(Arrays.asList(root, deepest), bst.inorder());
    }

    static class SearchLargestTestCase {
        int start;
        int step;
        int count;

        SearchLargestTestCase(int start, int step, int count) {
            this.start = start;
            this.step = step;
            this.count = count;
        }
    }

    static Stream<SearchLargestTestCase> searchLargestTestCases() {
        return Stream.of(
                new SearchLargestTestCase(-20, 10, 5),
                new SearchLargestTestCase(-30, 15, 4),
                new SearchLargestTestCase(0, 5, 6)
        );
    }

    @ParameterizedTest
    @MethodSource("searchLargestTestCases")
    public void givenAscendingInsertOrder_whenSearchLargest_thenAllStepsGoRightAndNoLeftTurns(SearchLargestTestCase testCase) {
        // given
        List<Integer> keys = generateAscendingKeys(testCase.start, testCase.step, testCase.count);
        for (int key : keys) {
            bst.insert(key);
        }
        int largest = keys.get(keys.size() - 1);
        bst.clearTraceLog();

        // when
        bst.search(largest);

        // then
        List<String> trace = bst.getTraceLog();
        for (int i = 0; i < keys.size() - 1; i++) {
            assertTrue(trace.contains("SEARCH_GO_RIGHT: " + keys.get(i) + ", " + largest));
        }
        assertTrue(trace.contains("SEARCH_FOUND: " + largest));
        assertFalse(trace.stream().anyMatch(s -> s.startsWith("SEARCH_GO_LEFT")));
    }

    static class SearchSmallestTestCase {
        int start;
        int step;
        int count;

        SearchSmallestTestCase(int start, int step, int count) {
            this.start = start;
            this.step = step;
            this.count = count;
        }
    }

    static Stream<SearchSmallestTestCase> searchSmallestTestCases() {
        return Stream.of(
                new SearchSmallestTestCase(20, 10, 5),
                new SearchSmallestTestCase(30, 15, 4),
                new SearchSmallestTestCase(50, 5, 6)
        );
    }

    @ParameterizedTest
    @MethodSource("searchSmallestTestCases")
    public void givenDescendingInsertOrder_whenSearchSmallest_thenAllStepsGoLeftAndNoRightTurns(SearchSmallestTestCase testCase) {
        // given
        List<Integer> keys = generateDescendingKeys(testCase.start, testCase.step, testCase.count);
        for (int key : keys) {
            bst.insert(key);
        }
        int smallest = keys.get(keys.size() - 1);
        bst.clearTraceLog();

        // when
        bst.search(smallest);

        // then
        List<String> trace = bst.getTraceLog();
        for (int i = 0; i < keys.size() - 1; i++) {
            assertTrue(trace.contains("SEARCH_GO_LEFT: " + keys.get(i) + ", " + smallest));
        }
        assertTrue(trace.contains("SEARCH_FOUND: " + smallest));
        assertFalse(trace.stream().anyMatch(s -> s.startsWith("SEARCH_GO_RIGHT")));
    }

    static class MultipleDeletesTestCase {
        int totalKeys;
        int deleteCount;
        int lowerBound;
        int upperBound;

        MultipleDeletesTestCase(int totalKeys, int deleteCount, int lowerBound, int upperBound) {
            this.totalKeys = totalKeys;
            this.deleteCount = deleteCount;
            this.lowerBound = lowerBound;
            this.upperBound = upperBound;
        }
    }

    static Stream<MultipleDeletesTestCase> multipleDeletesTestCases() {
        return Stream.of(
                new MultipleDeletesTestCase(15, 4, -250, 250),
                new MultipleDeletesTestCase(20, 5, -100, 100),
                new MultipleDeletesTestCase(10, 3, -50, 50)
        );
    }

    @ParameterizedTest
    @MethodSource("multipleDeletesTestCases")
    public void givenLargeTree_whenMultipleDeletes_thenInorderReflectsAllRemovals(MultipleDeletesTestCase testCase) {
        // given
        List<Integer> keys = generateUniqueRandomKeys(testCase.totalKeys, testCase.lowerBound, testCase.upperBound);
        for (int key : keys) {
            bst.insert(key);
        }
        List<Integer> toDelete = new ArrayList<>(keys.subList(0, testCase.deleteCount));
        Set<Integer> remaining = new TreeSet<>(keys);
        remaining.removeAll(toDelete);

        // when
        for (int key : toDelete) {
            bst.delete(key);
        }

        // then
        assertEquals(new ArrayList<>(remaining), bst.inorder());
    }

    @Test
    public void givenSingleElementTree_whenDeleteRoot_thenTreeBecomesEmpty() {
        // given
        int key = random.nextInt(200) - 100;
        bst.insert(key);
        bst.clearTraceLog();

        // when
        bst.delete(key);

        // then
        assertTrue(bst.isEmpty());
        List<String> trace = bst.getTraceLog();
        assertTrue(trace.contains("DELETE_NODE_FOUND: " + key));
        assertTrue(trace.contains("DELETE_NO_LEFT_CHILD: " + key + ", null"));
    }

    @Test
    public void givenTreeWithRootAndTwoChildren_whenPreorderAndPostorder_thenOrdersMatchExpected() {
        // given
        List<Integer> sorted = generateAscendingKeys(-15, 15, 3);
        List<Integer> insertOrder = generateBalancedInsertOrder(sorted);
        int root = insertOrder.get(0);
        int left = insertOrder.get(1);
        int right = insertOrder.get(2);
        for (int key : insertOrder) {
            bst.insert(key);
        }

        // when
        List<Integer> preorder = bst.preorder();
        List<Integer> postorder = bst.postorder();

        // then
        assertEquals(Arrays.asList(root, left, right), preorder);
        assertEquals(Arrays.asList(left, right, root), postorder);
    }

    @Test
    public void givenTree_whenDeleteNonExistentKey_thenTraceShowsNullNodeAndTreeUnchanged() {
        // given
        List<Integer> keys = generateUniqueRandomKeys(5, -50, 50);
        for (int key : keys) {
            bst.insert(key);
        }
        int missingKey = generateKeyNotIn(new HashSet<>(keys), 200, 400);
        List<Integer> inorderBefore = bst.inorder();
        bst.clearTraceLog();

        // when
        bst.delete(missingKey);

        // then
        List<String> trace = bst.getTraceLog();
        assertTrue(trace.contains("DELETE_NULL_NODE: " + missingKey));
        assertEquals(inorderBefore, bst.inorder());
    }

    @Test
    public void givenTreeWithThreeNodes_whenSearchRoot_thenFoundImmediatelyWithNoDirectionSteps() {
        // given
        List<Integer> sorted = generateAscendingKeys(-20, 20, 3);
        List<Integer> insertOrder = generateBalancedInsertOrder(sorted);
        int root = insertOrder.get(0);
        for (int key : insertOrder) {
            bst.insert(key);
        }
        bst.clearTraceLog();

        // when
        assertTrue(bst.search(root));

        // then
        List<String> trace = bst.getTraceLog();
        List<String> expected = Arrays.asList(
                "SEARCH_START: " + root,
                "SEARCH_REC_ENTER: " + root + ", " + root,
                "SEARCH_FOUND: " + root,
                "SEARCH_END: " + root + ", true"
        );
        assertEquals(expected, trace);
    }
}