package com.intelligence.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("IntelligenceComparator Tests")
class IntelligenceComparatorTest {
    private IntelligenceComparator comparator;
    private Human human1;
    private Human human2;
    private Dolphin dolphin1;

    @BeforeEach
    void setUp() {
        comparator = new IntelligenceComparator();
        human1 = new Human("human-1");
        human2 = new Human("human-2");
        dolphin1 = new Dolphin("dolphin-1");
    }

    @DisplayName("Given: two creatures with different intelligence, When: compare called, Then: should return positive if second is greater")
    @Test
    void testCompareCreaturesWithDifferentIntelligence() {
        human1.addAction(Action.TECHNOLOGICAL, 10);
        human2.addAction(Action.TECHNOLOGICAL, 5);
        
        assertTrue(comparator.compare(human1, human2) > 0);
    }

    @DisplayName("Given: two creatures with equal intelligence, When: compare called, Then: should return 0")
    @Test
    void testCompareCreaturesWithEqualIntelligence() {
        human1.addAction(Action.TECHNOLOGICAL, 5);
        human2.addAction(Action.TECHNOLOGICAL, 5);
        
        assertEquals(0, comparator.compare(human1, human2));
    }

    @DisplayName("Given: two creatures with different intelligence, When: compare called, Then: should return negative if first is less")
    @Test
    void testCompareCreaturesWithLowerIntelligence() {
        human1.addAction(Action.TECHNOLOGICAL, 3);
        human2.addAction(Action.TECHNOLOGICAL, 8);
        
        assertTrue(comparator.compare(human1, human2) < 0);
    }

    @DisplayName("Given: human and dolphin with positive intelligences, When: compare called, Then: should correctly compare them")
    @Test
    void testCompareHumanAndDolphin() {
        human1.addAction(Action.TECHNOLOGICAL, 10);
        dolphin1.addAction(Action.PLEASANT, 5);
        
        assertTrue(comparator.compare(human1, dolphin1) > 0);
    }

    @DisplayName("Given: creatures with negative intelligences, When: compare called, Then: should correctly order them")
    @Test
    void testCompareNegativeIntelligences() {
        human1.addAction(Action.PLEASANT, 3);
        human2.addAction(Action.PLEASANT, 8);
        
        assertTrue(comparator.compare(human1, human2) > 0);
    }
}