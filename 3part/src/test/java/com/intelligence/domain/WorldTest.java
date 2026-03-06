package com.intelligence.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WorldTest {
    private World world;
    private Human human1;
    private Human human2;
    private Dolphin dolphin1;
    private Dolphin dolphin2;

    @BeforeEach
    void setUp() {
        world = new World();
        human1 = new Human("human-1");
        human2 = new Human("human-2");
        dolphin1 = new Dolphin("dolphin-1");
        dolphin2 = new Dolphin("dolphin-2");
    }

    @Test
    void testNewWorldIsEmpty() {
        // given
        // when
        // then
        assertEquals(0, world.getAliveCount());
    }

    @Test
    void testAddCreature() {
        // given
        // when
        world.addCreature(human1);
        // then
        assertEquals(1, world.getAliveCount());
    }

    @Test
    void testAddMultipleCreatures() {
        // given
        // when
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        // then
        assertEquals(4, world.getAliveCount());
    }

    @Test
    void testAddNullCreature() {
        // given
        world.addCreature(human1);
        // when
        world.addCreature(null);
        // then
        assertEquals(1, world.getAliveCount());
    }

    @Test
    void testAddDeadCreature() {
        // given
        human1.kill();
        // when
        world.addCreature(human1);
        // then
        assertEquals(0, world.getAliveCount());
    }

    @Test
    void testGetAliveCreatures() {
        // given
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        // when
        List<Creature> alive = world.getAliveCreatures();
        // then
        assertEquals(3, alive.size());
    }

    @Test
    void testGetAliveCreaturesFiltersDeadOnes() {
        // given
        world.addCreature(human1);
        world.addCreature(human2);
        human2.kill();
        // when
        List<Creature> alive = world.getAliveCreatures();
        // then
        assertEquals(1, alive.size());
        assertTrue(alive.contains(human1));
        assertFalse(alive.contains(human2));
    }

    @Test
    void testGetAliveHumans() {
        // given
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        // when
        List<Human> humans = world.getAliveHumans();
        // then
        assertEquals(2, humans.size());
        assertTrue(humans.contains(human1));
        assertTrue(humans.contains(human2));
    }

    @Test
    void testGetAliveDolphins() {
        // given
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        // when
        List<Dolphin> dolphins = world.getAliveDolphins();
        // then
        assertEquals(2, dolphins.size());
        assertTrue(dolphins.contains(dolphin1));
        assertTrue(dolphins.contains(dolphin2));
    }

    @Test
    void testGetAliveHumansFiltersDeadOnes() {
        // given
        world.addCreature(human1);
        world.addCreature(human2);
        human1.kill();
        // when
        List<Human> humans = world.getAliveHumans();
        // then
        assertEquals(1, humans.size());
        assertTrue(humans.contains(human2));
    }

    @Test
    void testKillCreature() {
        // given
        world.addCreature(human1);
        // when
        world.killCreature(human1);
        // then
        assertFalse(human1.isAlive());
        assertEquals(0, world.getAliveCount());
    }

    @Test
    void testKillNullCreature() {
        // given
        world.addCreature(human1);
        // when
        world.killCreature(null);
        // then
        assertEquals(1, world.getAliveCount());
    }

    @Test
    void testGetRandomCreature() {
        // given
        List<Human> humans = List.of(human1, human2);
        // when
        Creature random = World.getRandomCreature(humans);
        // then
        assertTrue(humans.contains(random));
    }

    @Test
    void testGetRandomCreatureFromEmptyList() {
        // given
        List<Human> emptyList = List.of();
        // when
        Creature random = World.getRandomCreature(emptyList);
        // then
        assertNull(random);
    }

    @Test
    void testWorldToString() {
        // given
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        // when
        String result = world.toString();
        // then
        assertTrue(result.contains("alive=3"));
        assertTrue(result.contains("humans=2"));
        assertTrue(result.contains("dolphins=1"));
    }
}