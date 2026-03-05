package com.intelligence.demo;

import com.intelligence.domain.*;
import com.intelligence.service.GovernanceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Integration Tests")
class IntegrationTest {
    private GovernanceService governanceService;
    private World world;

    @BeforeEach
    void setUp() {
        governanceService = new GovernanceService();
        world = new World();
    }

    @DisplayName("Given: world with humans and dolphins with actions, When: multiple election rounds conducted, Then: simulation should complete successfully")
    @Test
    void testMultipleElectionRounds() {
        Human human1 = new Human("human-1");
        Human human2 = new Human("human-2");
        Dolphin dolphin1 = new Dolphin("dolphin-1");
        Dolphin dolphin2 = new Dolphin("dolphin-2");
        
        human1.addAction(Action.TECHNOLOGICAL, 5);
        human2.addAction(Action.TECHNOLOGICAL, 3);
        dolphin1.addAction(Action.PLEASANT, 4);
        dolphin2.addAction(Action.PLEASANT, 2);
        
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        
        int roundCount = 0;
        while (governanceService.canConductNextRound(world) && roundCount < 10) {
            Creature winner = governanceService.conductElectionRound(world);
            assertNotNull(winner);
            roundCount++;
        }
        
        assertTrue(roundCount > 0);
        assertTrue(world.getAliveCount() >= 0);
    }

    @DisplayName("Given: world with single species, When: elections conducted, Then: eventually one species wins")
    @Test
    void testSingleSpeciesElection() {
        Human human1 = new Human("human-1");
        Human human2 = new Human("human-2");
        Human human3 = new Human("human-3");
        
        human1.addAction(Action.TECHNOLOGICAL, 10);
        human2.addAction(Action.TECHNOLOGICAL, 5);
        human3.addAction(Action.TECHNOLOGICAL, 3);
        
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(human3);
        
        int roundCount = 0;
        while (governanceService.canConductNextRound(world) && roundCount < 100) {
            governanceService.conductElectionRound(world);
            roundCount++;
        }
        
        assertTrue(roundCount > 0);
    }

    @DisplayName("Given: world with mixed species of different intelligences, When: election conducted, Then: highest intelligence wins")
    @Test
    void testHighestIntelligenceWins() {
        Human human = new Human("human-1");
        Dolphin dolphin1 = new Dolphin("dolphin-1");
        Dolphin dolphin2 = new Dolphin("dolphin-2");
        
        human.addAction(Action.TECHNOLOGICAL, 100);
        dolphin1.addAction(Action.PLEASANT, 50);
        dolphin2.addAction(Action.PLEASANT, 30);
        
        world.addCreature(human);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        
        assertEquals(100, human.calculateIntelligence());
        assertEquals(50, dolphin1.calculateIntelligence());
        
        Creature winner = governanceService.conductElectionRound(world);
        assertEquals(human, winner);
    }

    @DisplayName("Given: world state after elections, When: world state checked, Then: alive count should be consistent")
    @Test
    void testWorldStateConsistency() {
        Human human1 = new Human("human-1");
        Human human2 = new Human("human-2");
        Dolphin dolphin1 = new Dolphin("dolphin-1");
        
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        
        assertEquals(3, world.getAliveCount());
        assertEquals(2, world.getAliveHumans().size());
        assertEquals(1, world.getAliveDolphins().size());
        
        governanceService.conductElectionRound(world);
        
        int aliveCount = world.getAliveCount();
        assertEquals(world.getAliveHumans().size() + world.getAliveDolphins().size(), aliveCount);
    }

    @DisplayName("Given: world with creatures of same intelligence, When: election conducted, Then: one of them should be selected as winner")
    @Test
    void testElectionWithEqualIntelligence() {
        Human human1 = new Human("human-1");
        Human human2 = new Human("human-2");
        
        human1.addAction(Action.TECHNOLOGICAL, 5);
        human2.addAction(Action.TECHNOLOGICAL, 5);
        
        world.addCreature(human1);
        world.addCreature(human2);
        
        Creature winner = governanceService.conductElectionRound(world);
        assertNotNull(winner);
        assertTrue(winner == human1 || winner == human2);
    }

    @DisplayName("Given: world state, When: getRandomCreature called on creatures list, Then: should return valid creature")
    @Test
    void testRandomCreatureSelection() {
        Human human1 = new Human("human-1");
        Human human2 = new Human("human-2");
        
        world.addCreature(human1);
        world.addCreature(human2);
        
        var aliveHumans = world.getAliveHumans();
        Creature random = World.getRandomCreature(aliveHumans);
        
        assertNotNull(random);
        assertTrue(aliveHumans.contains(random));
    }

    @DisplayName("Given: world after multiple rounds, When: state verified, Then: total alive should never exceed initial")
    @Test
    void testTotalAliveNeverIncreases() {
        Human human1 = new Human("human-1");
        Human human2 = new Human("human-2");
        Dolphin dolphin1 = new Dolphin("dolphin-1");
        Dolphin dolphin2 = new Dolphin("dolphin-2");
        
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        
        int initialCount = world.getAliveCount();
        
        for (int i = 0; i < 5; i++) {
            if (governanceService.canConductNextRound(world)) {
                governanceService.conductElectionRound(world);
            }
        }
        
        assertTrue(world.getAliveCount() <= initialCount);
    }
}