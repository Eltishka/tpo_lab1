package com.intelligence.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HumanTest {
    private Human human;

    @BeforeEach
    void setUp() {
        human = new Human("human-1");
    }

    @Test
    void testNewHumanIntelligence() {
        // given
        // when
        // then
        assertEquals(0, human.calculateIntelligence());
    }

    @Test
    void testHumanIntelligenceWithTechnological() {
        // given
        human.addAction(Action.TECHNOLOGICAL, 10);
        // when
        // then
        assertEquals(10, human.calculateIntelligence());
    }

    @Test
    void testHumanIntelligenceWithPleasant() {
        // given
        human.addAction(Action.PLEASANT, 5);
        // when
        // then
        assertEquals(-5, human.calculateIntelligence());
    }

    @Test
    void testHumanIntelligenceWithBothActions() {
        // given
        human.addAction(Action.TECHNOLOGICAL, 15);
        human.addAction(Action.PLEASANT, 3);
        // when
        // then
        assertEquals(12, human.calculateIntelligence());
    }

    @Test
    void testHumanIntelligenceWithEqualActions() {
        // given
        human.addAction(Action.TECHNOLOGICAL, 7);
        human.addAction(Action.PLEASANT, 7);
        // when
        // then
        assertEquals(0, human.calculateIntelligence());
    }

    @Test
    void testHumanId() {
        // given
        // when
        // then
        assertEquals("human-1", human.getId());
    }

    @Test
    void testHumanIsAliveByDefault() {
        // given
        // when
        // then
        assertTrue(human.isAlive());
    }
}