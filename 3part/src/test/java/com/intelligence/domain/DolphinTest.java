package com.intelligence.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Dolphin Tests")
class DolphinTest {
    private Dolphin dolphin;

    @BeforeEach
    void setUp() {
        dolphin = new Dolphin("dolphin-1");
    }

    @DisplayName("Given: new dolphin, When: calculateIntelligence called, Then: should return 0")
    @Test
    void testNewDolphinIntelligence() {
        assertEquals(0, dolphin.calculateIntelligence());
    }

    @DisplayName("Given: dolphin with pleasant actions, When: calculateIntelligence called, Then: should return positive value")
    @Test
    void testDolphinIntelligenceWithPleasant() {
        dolphin.addAction(Action.PLEASANT, 8);
        assertEquals(8, dolphin.calculateIntelligence());
    }

    @DisplayName("Given: dolphin with technological actions, When: calculateIntelligence called, Then: should return negative value")
    @Test
    void testDolphinIntelligenceWithTechnological() {
        dolphin.addAction(Action.TECHNOLOGICAL, 6);
        assertEquals(-6, dolphin.calculateIntelligence());
    }

    @DisplayName("Given: dolphin with both types of actions, When: calculateIntelligence called, Then: should return correct difference")
    @Test
    void testDolphinIntelligenceWithBothActions() {
        dolphin.addAction(Action.PLEASANT, 12);
        dolphin.addAction(Action.TECHNOLOGICAL, 4);
        assertEquals(8, dolphin.calculateIntelligence());
    }

    @DisplayName("Given: dolphin with equal actions, When: calculateIntelligence called, Then: should return 0")
    @Test
    void testDolphinIntelligenceWithEqualActions() {
        dolphin.addAction(Action.PLEASANT, 5);
        dolphin.addAction(Action.TECHNOLOGICAL, 5);
        assertEquals(0, dolphin.calculateIntelligence());
    }

    @DisplayName("Given: dolphin created, When: id checked, Then: should return correct id")
    @Test
    void testDolphinId() {
        assertEquals("dolphin-1", dolphin.getId());
    }

    @DisplayName("Given: dolphin created, When: isAlive checked, Then: should be true")
    @Test
    void testDolphinIsAliveByDefault() {
        assertTrue(dolphin.isAlive());
    }
}