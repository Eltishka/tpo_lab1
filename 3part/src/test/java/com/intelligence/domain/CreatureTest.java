package com.intelligence.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreatureTest {
    private Creature creature;

    @BeforeEach
    void setUp() {
        creature = new Human("test-1");
    }

    @Test
    void testNewCreatureIsAlive() {
        // given
        // when
        // then
        assertTrue(creature.isAlive());
    }

    @Test
    void testGetId() {
        // given
        // when
        // then
        assertEquals("test-1", creature.getId());
    }

    @Test
    void testAddAction() {
        // given
        // when
        creature.addAction(Action.PLEASANT, 5);
        // then
        assertEquals(5, creature.getActionCount(Action.PLEASANT));
    }

    @Test
    void testAddActionMultipleTimes() {
        // given
        creature.addAction(Action.TECHNOLOGICAL, 3);
        // when
        creature.addAction(Action.TECHNOLOGICAL, 2);
        // then
        assertEquals(5, creature.getActionCount(Action.TECHNOLOGICAL));
    }

    @Test
    void testGetActionCountDefault() {
        // given
        // when
        // then
        assertEquals(0, creature.getActionCount(Action.TECHNOLOGICAL));
        assertEquals(0, creature.getActionCount(Action.PLEASANT));
    }

    @Test
    void testKillCreature() {
        // given
        // when
        creature.kill();
        // then
        assertFalse(creature.isAlive());
    }

    @Test
    void testToString() {
        // given
        creature.addAction(Action.PLEASANT, 2);
        creature.addAction(Action.TECHNOLOGICAL, 3);
        // when
        String result = creature.toString();
        // then
        assertTrue(result.contains("Human"));
        assertTrue(result.contains("test-1"));
        assertTrue(result.contains("pleasant=2"));
        assertTrue(result.contains("technological=3"));
        assertTrue(result.contains("alive=true"));
    }

    @Test
    void testToStringWhenDead() {
        // given
        creature.kill();
        // when
        String result = creature.toString();
        // then
        assertTrue(result.contains("alive=false"));
    }
}