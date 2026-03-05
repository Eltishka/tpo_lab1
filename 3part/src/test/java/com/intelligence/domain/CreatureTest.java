package com.intelligence.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Creature Tests")
class CreatureTest {
    private Creature creature;

    @BeforeEach
    void setUp() {
        creature = new Human("test-1");
    }

    @DisplayName("Given: new creature, When: created, Then: should be alive")
    @Test
    void testNewCreatureIsAlive() {
        assertTrue(creature.isAlive());
    }

    @DisplayName("Given: new creature, When: getId called, Then: should return correct id")
    @Test
    void testGetId() {
        assertEquals("test-1", creature.getId());
    }

    @DisplayName("Given: new creature, When: addAction called, Then: action count should increase")
    @Test
    void testAddAction() {
        creature.addAction(Action.PLEASANT, 5);
        assertEquals(5, creature.getActionCount(Action.PLEASANT));
    }

    @DisplayName("Given: creature with actions, When: addAction called multiple times, Then: should accumulate counts")
    @Test
    void testAddActionMultipleTimes() {
        creature.addAction(Action.TECHNOLOGICAL, 3);
        creature.addAction(Action.TECHNOLOGICAL, 2);
        assertEquals(5, creature.getActionCount(Action.TECHNOLOGICAL));
    }

    @DisplayName("Given: new creature, When: getActionCount called for non-existing action, Then: should return 0")
    @Test
    void testGetActionCountDefault() {
        assertEquals(0, creature.getActionCount(Action.TECHNOLOGICAL));
        assertEquals(0, creature.getActionCount(Action.PLEASANT));
    }

    @DisplayName("Given: alive creature, When: kill called, Then: should be dead")
    @Test
    void testKillCreature() {
        creature.kill();
        assertFalse(creature.isAlive());
    }

    @DisplayName("Given: creature with actions, When: toString called, Then: should contain all information")
    @Test
    void testToString() {
        creature.addAction(Action.PLEASANT, 2);
        creature.addAction(Action.TECHNOLOGICAL, 3);
        String result = creature.toString();
        
        assertTrue(result.contains("Human"));
        assertTrue(result.contains("test-1"));
        assertTrue(result.contains("pleasant=2"));
        assertTrue(result.contains("technological=3"));
        assertTrue(result.contains("alive=true"));
    }

    @DisplayName("Given: dead creature, When: toString called, Then: should show alive=false")
    @Test
    void testToStringWhenDead() {
        creature.kill();
        String result = creature.toString();
        assertTrue(result.contains("alive=false"));
    }
}