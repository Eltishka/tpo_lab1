package com.intelligence.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("World Tests")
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

    @DisplayName("Given: new world, When: getAliveCount called, Then: should return 0")
    @Test
    void testNewWorldIsEmpty() {
        assertEquals(0, world.getAliveCount());
    }

    @DisplayName("Given: world with one creature, When: addCreature called, Then: getAliveCount should return 1")
    @Test
    void testAddCreature() {
        world.addCreature(human1);
        assertEquals(1, world.getAliveCount());
    }

    @DisplayName("Given: world with multiple creatures, When: addCreature called multiple times, Then: getAliveCount should return correct count")
    @Test
    void testAddMultipleCreatures() {
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        
        assertEquals(4, world.getAliveCount());
    }

    @DisplayName("Given: world with creatures, When: addCreature called with null, Then: should not add it")
    @Test
    void testAddNullCreature() {
        world.addCreature(human1);
        world.addCreature(null);
        
        assertEquals(1, world.getAliveCount());
    }

    @DisplayName("Given: world with dead creature, When: addCreature called with dead creature, Then: should not add it")
    @Test
    void testAddDeadCreature() {
        human1.kill();
        world.addCreature(human1);
        
        assertEquals(0, world.getAliveCount());
    }

    @DisplayName("Given: world with creatures, When: getAliveCreatures called, Then: should return list of alive creatures")
    @Test
    void testGetAliveCreatures() {
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        
        List<Creature> alive = world.getAliveCreatures();
        assertEquals(3, alive.size());
    }

    @DisplayName("Given: world with alive and dead creatures, When: getAliveCreatures called, Then: should return only alive ones")
    @Test
    void testGetAliveCreaturesFiltersDeadOnes() {
        world.addCreature(human1);
        world.addCreature(human2);
        human2.kill();
        
        List<Creature> alive = world.getAliveCreatures();
        assertEquals(1, alive.size());
        assertTrue(alive.contains(human1));
        assertFalse(alive.contains(human2));
    }

    @DisplayName("Given: world with humans and dolphins, When: getAliveHumans called, Then: should return only humans")
    @Test
    void testGetAliveHumans() {
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        
        List<Human> humans = world.getAliveHumans();
        assertEquals(2, humans.size());
        assertTrue(humans.contains(human1));
        assertTrue(humans.contains(human2));
    }

    @DisplayName("Given: world with humans and dolphins, When: getAliveDolphins called, Then: should return only dolphins")
    @Test
    void testGetAliveDolphins() {
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        
        List<Dolphin> dolphins = world.getAliveDolphins();
        assertEquals(2, dolphins.size());
        assertTrue(dolphins.contains(dolphin1));
        assertTrue(dolphins.contains(dolphin2));
    }

    @DisplayName("Given: world with dead humans, When: getAliveHumans called, Then: should not return dead ones")
    @Test
    void testGetAliveHumansFiltersDeadOnes() {
        world.addCreature(human1);
        world.addCreature(human2);
        human1.kill();
        
        List<Human> humans = world.getAliveHumans();
        assertEquals(1, humans.size());
        assertTrue(humans.contains(human2));
    }

    @DisplayName("Given: world with creature, When: killCreature called, Then: creature should be dead")
    @Test
    void testKillCreature() {
        world.addCreature(human1);
        world.killCreature(human1);
        
        assertFalse(human1.isAlive());
        assertEquals(0, world.getAliveCount());
    }

    @DisplayName("Given: world with null creature, When: killCreature called with null, Then: should not throw exception")
    @Test
    void testKillNullCreature() {
        world.addCreature(human1);
        world.killCreature(null);
        
        assertEquals(1, world.getAliveCount());
    }

    @DisplayName("Given: list of creatures, When: getRandomCreature called, Then: should return one of them")
    @Test
    void testGetRandomCreature() {
        List<Human> humans = List.of(human1, human2);
        
        Creature random = World.getRandomCreature(humans);
        assertTrue(humans.contains(random));
    }

    @DisplayName("Given: empty list, When: getRandomCreature called, Then: should return null")
    @Test
    void testGetRandomCreatureFromEmptyList() {
        List<Human> emptyList = List.of();
        
        Creature random = World.getRandomCreature(emptyList);
        assertNull(random);
    }

    @DisplayName("Given: world with creatures, When: toString called, Then: should contain correct information")
    @Test
    void testWorldToString() {
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        
        String result = world.toString();
        assertTrue(result.contains("alive=3"));
        assertTrue(result.contains("humans=2"));
        assertTrue(result.contains("dolphins=1"));
    }
}