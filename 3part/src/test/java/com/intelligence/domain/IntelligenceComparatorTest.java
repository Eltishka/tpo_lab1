package com.intelligence.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    void testCompareCreaturesWithDifferentIntelligence() {
        // given
        human1.addAction(Action.TECHNOLOGICAL, 10);
        human2.addAction(Action.TECHNOLOGICAL, 5);
        // when
        // then
        assertTrue(humanComparator.compare(human1, human2) > 0);
    }

    @Test
    void testCompareCreaturesWithEqualIntelligence() {
        // given
        human1.addAction(Action.TECHNOLOGICAL, 5);
        human2.addAction(Action.TECHNOLOGICAL, 5);
        // when
        // then
        assertEquals(0, humanComparator.compare(human1, human2));
    }

    @Test
    void testCompareCreaturesWithLowerIntelligence() {
        // given
        human1.addAction(Action.TECHNOLOGICAL, 3);
        human2.addAction(Action.TECHNOLOGICAL, 8);
        // when
        // then
        assertTrue(humanComparator.compare(human1, human2) < 0);
    }

    @Test
    void testCompareHumanAndDolphin() {
        // given
        dolphin1.addAction(Action.PLEASANT, 10);
        dolphin2.addAction(Action.PLEASANT, 5);
        // when
        // then
        assertTrue(dolphinComparator.compare(dolphin1, dolphin2) > 0);
    }

    @Test
    void testCompareNegativeIntelligences() {
        // given
        human1.addAction(Action.PLEASANT, 3);
        human2.addAction(Action.PLEASANT, 8);
        // when
        // then
        assertTrue(humanComparator.compare(human1, human2) > 0);
    }

    @Test
    void testHumanComparatorWithMixedActions() {
        // given
        human1.addAction(Action.TECHNOLOGICAL, 5);
        human1.addAction(Action.PLEASANT, 2);
        human2.addAction(Action.TECHNOLOGICAL, 3);
        human2.addAction(Action.PLEASANT, 1);
        // when
        // then
        assertTrue(humanComparator.compare(human1, human2) > 0);
    }

    @Test
    void testDolphinComparatorWithMixedActions() {
        // given
        dolphin1.addAction(Action.PLEASANT, 5);
        dolphin1.addAction(Action.TECHNOLOGICAL, 2);
        dolphin2.addAction(Action.PLEASANT, 3);
        dolphin2.addAction(Action.TECHNOLOGICAL, 1);
        // when
        // then
        assertTrue(dolphinComparator.compare(dolphin1, dolphin2) > 0);
    }
}