package com.intelligence.service;

import com.intelligence.domain.Creature;
import com.intelligence.domain.Dolphin;
import com.intelligence.domain.Human;
import com.intelligence.domain.World;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("WarService Tests")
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

    @DisplayName("Given: world with only one human winner, When: executeConsequences called, Then: human should stay alive")
    @Test
    void testHumanWinsWhenOnlyOneHuman() {
        world.addCreature(human1);
        world.addCreature(dolphin1);
        
        warService.executeConsequences(world, human1);
        
        assertTrue(human1.isAlive());
    }

    @DisplayName("Given: world with multiple humans and human wins, When: executeConsequences called, Then: winning human should die")
    @Test
    void testHumanWinsWhenMultipleHumans() {
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        
        warService.executeConsequences(world, human1);
        
        assertFalse(human1.isAlive());
    }

    @DisplayName("Given: world with dolphins and dolphin wins but no humans, When: executeConsequences called, Then: no dolphins should die")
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

    @DisplayName("Given: world with humans and dolphin wins, When: executeConsequences called, Then: 2 dolphins should die")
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

    @DisplayName("Given: world with humans and one other dolphin and dolphin wins, When: executeConsequences called, Then: 1 dolphin should die")
    @Test
    void testDolphinWinsWithOnlyOneOtherDolphin() {
        world.addCreature(human1);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        
        warService.executeConsequences(world, dolphin1);
        
        assertFalse(dolphin2.isAlive());
    }

    @DisplayName("Given: world with humans and no other dolphins and dolphin wins, When: executeConsequences called, Then: winning dolphin should stay alive")
    @Test
    void testDolphinWinsWithNoOtherDolphins() {
        world.addCreature(human1);
        world.addCreature(dolphin1);
        
        warService.executeConsequences(world, dolphin1);
        
        assertTrue(dolphin1.isAlive());
    }

    @DisplayName("Given: empty world, When: shouldContinueElections called, Then: should return false")
    @Test
    void testShouldContinueElectionsWithEmptyWorld() {
        assertFalse(warService.shouldContinueElections(world));
    }

    @DisplayName("Given: world with alive creatures, When: shouldContinueElections called, Then: should return true")
    @Test
    void testShouldContinueElectionsWithAliveCreatures() {
        world.addCreature(human1);
        
        assertTrue(warService.shouldContinueElections(world));
    }

    @DisplayName("Given: world with only dead creatures, When: shouldContinueElections called, Then: should return false")
    @Test
    void testShouldContinueElectionsWithDeadCreatures() {
        world.addCreature(human1);
        human1.kill();
        
        assertFalse(warService.shouldContinueElections(world));
    }

    @DisplayName("Given: null creature as winner, When: executeConsequences called, Then: should not throw exception")
    @Test
    void testExecuteConsequencesWithNullWinner() {
        world.addCreature(human1);
        
        assertDoesNotThrow(() -> warService.executeConsequences(world, null));
    }
}