package com.intelligence.service;

import com.intelligence.domain.Creature;
import com.intelligence.domain.Dolphin;
import com.intelligence.domain.Human;
import com.intelligence.domain.World;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("GovernanceService Tests")
class GovernanceServiceTest {
    private GovernanceService governanceService;
    private World world;
    private Human human1;
    private Human human2;
    private Dolphin dolphin1;
    private Dolphin dolphin2;

    @BeforeEach
    void setUp() {
        governanceService = new GovernanceService();
        world = new World();
        human1 = new Human("human-1");
        human2 = new Human("human-2");
        dolphin1 = new Dolphin("dolphin-1");
        dolphin2 = new Dolphin("dolphin-2");
    }

    @DisplayName("Given: empty world, When: conductElectionRound called, Then: should throw IllegalArgumentException")
    @Test
    void testConductElectionRoundWithEmptyWorld() {
        assertThrows(IllegalArgumentException.class, () -> governanceService.conductElectionRound(world));
    }

    @DisplayName("Given: world with creatures, When: conductElectionRound called, Then: should return most intelligent creature")
    @Test
    void testConductElectionRoundReturnsMostIntelligent() {
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 10);
        human2.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        world.addCreature(human1);
        world.addCreature(human2);
        
        Creature winner = governanceService.conductElectionRound(world);
        assertEquals(human1, winner);
    }

    @DisplayName("Given: world with multiple humans and human wins, When: conductElectionRound called, Then: should execute consequences (winner dies)")
    @Test
    void testConductElectionRoundExecutesConsequences() {
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 10);
        world.addCreature(human1);
        world.addCreature(human2);
        
        Creature winner = governanceService.conductElectionRound(world);
        
        assertTrue(winner == human1 || winner == human2);
        assertFalse(human1.isAlive());
    }

    @DisplayName("Given: world with humans and dolphins, When: conductElectionRound called with dolphin winning, Then: should execute consequences (dolphins die)")
    @Test
    void testConductElectionRoundWithDolphinWinner() {
        human1.addAction(com.intelligence.domain.Action.PLEASANT, 5);
        dolphin1.addAction(com.intelligence.domain.Action.PLEASANT, 10);
        world.addCreature(human1);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        
        Creature winner = governanceService.conductElectionRound(world);
        
        assertEquals(dolphin1, winner);
        assertFalse(dolphin2.isAlive());
    }

    @DisplayName("Given: world with creatures, When: canConductNextRound called, Then: should return true if creatures alive")
    @Test
    void testCanConductNextRoundWithAliveCreatures() {
        world.addCreature(human1);
        world.addCreature(dolphin1);
        
        assertTrue(governanceService.canConductNextRound(world));
    }

    @DisplayName("Given: empty world, When: canConductNextRound called, Then: should return false")
    @Test
    void testCanConductNextRoundWithEmptyWorld() {
        assertFalse(governanceService.canConductNextRound(world));
    }

    @DisplayName("Given: world with one creature, When: conductElectionRound called multiple times, Then: should handle properly")
    @Test
    void testConductElectionRoundWithSingleCreature() {
        world.addCreature(human1);
        
        Creature winner = governanceService.conductElectionRound(world);
        assertEquals(human1, winner);
        assertTrue(human1.isAlive());
    }

    @DisplayName("Given: world after human wins and dies, When: canConductNextRound called, Then: should reflect new state")
    @Test
    void testCanConductNextRoundAfterRound() {
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 10);
        world.addCreature(human1);
        world.addCreature(human2);
        
        assertTrue(governanceService.canConductNextRound(world));
        
        governanceService.conductElectionRound(world);
        
        assertTrue(governanceService.canConductNextRound(world));
    }

    @DisplayName("Given: world with mixed intelligence creatures, When: conductElectionRound called, Then: should select and process winner correctly")
    @Test
    void testConductElectionRoundWithMixedIntelligence() {
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        human2.addAction(com.intelligence.domain.Action.PLEASANT, 2);
        dolphin1.addAction(com.intelligence.domain.Action.PLEASANT, 8);
        dolphin2.addAction(com.intelligence.domain.Action.PLEASANT, 3);
        
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        
        Creature winner = governanceService.conductElectionRound(world);
        assertNotNull(winner);
        assertTrue(world.getAliveCount() > 0);
    }
}