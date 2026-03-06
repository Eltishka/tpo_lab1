package com.intelligence.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("IntelligenceComparator Tests")
class IntelligenceComparatorTest {
    private HumanIntelligenceComparator humanComparator;
    private DolphinIntelligenceComparator dolphinComparator;
    private Human human1;
    private Human human2;
    private Dolphin dolphin1;
    private Dolphin dolphin2;

    @BeforeEach
    void setUp() {
        humanComparator = new HumanIntelligenceComparator();
        dolphinComparator = new DolphinIntelligenceComparator();
        human1 = new Human("human-1");
        human2 = new Human("human-2");
        dolphin1 = new Dolphin("dolphin-1");
        dolphin2 = new Dolphin("dolphin-2");
    }

    @DisplayName("Given: two humans with different intelligence, When: human comparator called, Then: should return positive if first is greater")
    @Test
    void testCompareCreaturesWithDifferentIntelligence() {
        human1.addAction(Action.TECHNOLOGICAL, 10);
        human2.addAction(Action.TECHNOLOGICAL, 5);
        
        assertTrue(humanComparator.compare(human1, human2) > 0);
    }

    @DisplayName("Given: two humans with equal intelligence, When: human comparator called, Then: should return 0")
    @Test
    void testCompareCreaturesWithEqualIntelligence() {
        human1.addAction(Action.TECHNOLOGICAL, 5);
        human2.addAction(Action.TECHNOLOGICAL, 5);
        
        assertEquals(0, humanComparator.compare(human1, human2));
    }

    @DisplayName("Given: two humans with different intelligence, When: human comparator called, Then: should return negative if first is less")
    @Test
    void testCompareCreaturesWithLowerIntelligence() {
        human1.addAction(Action.TECHNOLOGICAL, 3);
        human2.addAction(Action.TECHNOLOGICAL, 8);
        
        assertTrue(humanComparator.compare(human1, human2) < 0);
    }

    @DisplayName("Given: two dolphins with different intelligence, When: dolphin comparator called, Then: should correctly compare them")
    @Test
    void testCompareHumanAndDolphin() {
        dolphin1.addAction(Action.PLEASANT, 10);
        dolphin2.addAction(Action.PLEASANT, 5);
        
        assertTrue(dolphinComparator.compare(dolphin1, dolphin2) > 0);
    }

    @DisplayName("Given: humans with negative intelligence by human standards, When: human comparator called, Then: should correctly order them")
    @Test
    void testCompareNegativeIntelligences() {
        human1.addAction(Action.PLEASANT, 3);
        human2.addAction(Action.PLEASANT, 8);
        
        assertTrue(humanComparator.compare(human1, human2) > 0);
    }

    @DisplayName("Given: humans with technological and pleasant actions, When: human comparator called, Then: should evaluate correctly")
    @Test
    void testHumanComparatorWithMixedActions() {
        human1.addAction(Action.TECHNOLOGICAL, 5);
        human1.addAction(Action.PLEASANT, 2);
        human2.addAction(Action.TECHNOLOGICAL, 3);
        human2.addAction(Action.PLEASANT, 1);
        
        assertTrue(humanComparator.compare(human1, human2) > 0);
    }

    @DisplayName("Given: dolphins with pleasant and technological actions, When: dolphin comparator called, Then: should evaluate correctly")
    @Test
    void testDolphinComparatorWithMixedActions() {
        dolphin1.addAction(Action.PLEASANT, 5);
        dolphin1.addAction(Action.TECHNOLOGICAL, 2);
        dolphin2.addAction(Action.PLEASANT, 3);
        dolphin2.addAction(Action.TECHNOLOGICAL, 1);
        
        assertTrue(dolphinComparator.compare(dolphin1, dolphin2) > 0);
    }
}