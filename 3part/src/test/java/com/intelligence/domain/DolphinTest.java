package com.intelligence.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DolphinTest {
    private Dolphin dolphin;

    @BeforeEach
    void setUp() {
        dolphin = new Dolphin("dolphin-1");
    }

    @Test
    void testNewDolphinIntelligence() {
        // given
        // when
        // then
        assertEquals(0, dolphin.calculateIntelligence());
    }

    @Test
    void testDolphinIntelligenceWithPleasant() {
        // given
        dolphin.addAction(Action.PLEASANT, 8);
        // when
        // then
        assertEquals(8, dolphin.calculateIntelligence());
    }

    @Test
    void testDolphinIntelligenceWithTechnological() {
        // given
        dolphin.addAction(Action.TECHNOLOGICAL, 6);
        // when
        // then
        assertEquals(-6, dolphin.calculateIntelligence());
    }

    @Test
    void testDolphinIntelligenceWithBothActions() {
        // given
        dolphin.addAction(Action.PLEASANT, 12);
        dolphin.addAction(Action.TECHNOLOGICAL, 4);
        // when
        // then
        assertEquals(8, dolphin.calculateIntelligence());
    }

    @Test
    void testDolphinIntelligenceWithEqualActions() {
        // given
        dolphin.addAction(Action.PLEASANT, 5);
        dolphin.addAction(Action.TECHNOLOGICAL, 5);
        // when
        // then
        assertEquals(0, dolphin.calculateIntelligence());
    }

    @Test
    void testDolphinId() {
        // given
        // when
        // then
        assertEquals("dolphin-1", dolphin.getId());
    }

    @Test
    void testDolphinIsAliveByDefault() {
        // given
        // when
        // then
        assertTrue(dolphin.isAlive());
    }
}