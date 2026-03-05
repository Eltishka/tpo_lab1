package com.intelligence.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Human Tests")
class HumanTest {
    private Human human;

    @BeforeEach
    void setUp() {
        human = new Human("human-1");
    }

    @DisplayName("Given: new human, When: calculateIntelligence called, Then: should return 0")
    @Test
    void testNewHumanIntelligence() {
        assertEquals(0, human.calculateIntelligence());
    }

    @DisplayName("Given: human with technological actions, When: calculateIntelligence called, Then: should return positive value")
    @Test
    void testHumanIntelligenceWithTechnological() {
        human.addAction(Action.TECHNOLOGICAL, 10);
        assertEquals(10, human.calculateIntelligence());
    }

    @DisplayName("Given: human with pleasant actions, When: calculateIntelligence called, Then: should return negative value")
    @Test
    void testHumanIntelligenceWithPleasant() {
        human.addAction(Action.PLEASANT, 5);
        assertEquals(-5, human.calculateIntelligence());
    }

    @DisplayName("Given: human with both types of actions, When: calculateIntelligence called, Then: should return difference")
    @Test
    void testHumanIntelligenceWithBothActions() {
        human.addAction(Action.TECHNOLOGICAL, 15);
        human.addAction(Action.PLEASANT, 3);
        assertEquals(12, human.calculateIntelligence());
    }

    @DisplayName("Given: human with equal actions, When: calculateIntelligence called, Then: should return 0")
    @Test
    void testHumanIntelligenceWithEqualActions() {
        human.addAction(Action.TECHNOLOGICAL, 7);
        human.addAction(Action.PLEASANT, 7);
        assertEquals(0, human.calculateIntelligence());
    }

    @DisplayName("Given: human created, When: id checked, Then: should return correct id")
    @Test
    void testHumanId() {
        assertEquals("human-1", human.getId());
    }

    @DisplayName("Given: human created, When: isAlive checked, Then: should be true")
    @Test
    void testHumanIsAliveByDefault() {
        assertTrue(human.isAlive());
    }
}