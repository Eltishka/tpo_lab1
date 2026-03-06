package com.intelligence.service;

import com.intelligence.domain.Creature;
import com.intelligence.domain.Dolphin;
import com.intelligence.domain.Human;
import com.intelligence.domain.World;
import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class WarServiceTest {
    private WarService warService;
    private World world;
    private Human human1;
    private Human human2;
    private Dolphin dolphin1;
    private Dolphin dolphin2;
    private Dolphin dolphin3;

    @BeforeEach
    void setUp() {
        warService = new WarService();
        world = new World();
        human1 = new Human("human-1");
        human2 = new Human("human-2");
        dolphin1 = new Dolphin("dolphin-1");
        dolphin2 = new Dolphin("dolphin-2");
        dolphin3 = new Dolphin("dolphin-3");
    }

    
    @Test
    void testHumanWinsWhenOnlyOneHuman() {
        world.addCreature(human1);
        world.addCreature(dolphin1);
        
        warService.executeConsequences(world, human1);
        
        assertTrue(human1.isAlive());
    }

    
    @Test
    void testHumanWinsWhenMultipleHumans() {
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        
        warService.executeConsequences(world, human1);
        
        assertFalse(human1.isAlive());
    }

    
    @Test
    void testDolphinWinsWithoutHumans() {
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        world.addCreature(dolphin3);
        
        int aliveBeforeCount = world.getAliveCount();
        warService.executeConsequences(world, dolphin1);
        int aliveAfterCount = world.getAliveCount();
        
        assertEquals(aliveBeforeCount, aliveAfterCount);
    }

    
    @Test
    void testDolphinWinsWithHumans() {
        world.addCreature(human1);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        world.addCreature(dolphin3);
        
        warService.executeConsequences(world, dolphin1);
        
        int deadDolphins = 0;
        if (!dolphin2.isAlive()) deadDolphins++;
        if (!dolphin3.isAlive()) deadDolphins++;
        
        assertEquals(2, deadDolphins);
    }

    
    @Test
    void testDolphinWinsWithOnlyOneOtherDolphin() {
        world.addCreature(human1);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        
        warService.executeConsequences(world, dolphin1);
        
        assertFalse(dolphin2.isAlive());
    }

    
    @Test
    void testDolphinWinsWithNoOtherDolphins() {
        world.addCreature(human1);
        world.addCreature(dolphin1);
        
        warService.executeConsequences(world, dolphin1);
        
        assertTrue(dolphin1.isAlive());
    }

    
    @Test
    void testShouldContinueElectionsWithEmptyWorld() {
        assertFalse(warService.shouldContinueElections(world));
    }

    
    @Test
    void testShouldContinueElectionsWithAliveCreatures() {
        world.addCreature(human1);
        
        assertTrue(warService.shouldContinueElections(world));
    }

    
    @Test
    void testShouldContinueElectionsWithDeadCreatures() {
        world.addCreature(human1);
        human1.kill();
        
        assertFalse(warService.shouldContinueElections(world));
    }

    
    @Test
    void testExecuteConsequencesWithNullWinner() {
        world.addCreature(human1);
        
        assertDoesNotThrow(() -> warService.executeConsequences(world, null));
    }
}