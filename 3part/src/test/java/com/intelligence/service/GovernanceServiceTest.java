package com.intelligence.service;

import com.intelligence.domain.Creature;
import com.intelligence.domain.Dolphin;
import com.intelligence.domain.Human;
import com.intelligence.domain.World;
import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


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

    
    @Test
    void testConductElectionRoundWithEmptyWorld() {
        // given
        // when
        // given
        assertThrows(IllegalArgumentException.class, () -> governanceService.conductElectionRound(world));
    }

    
    @Test
    void testConductElectionRoundReturnsMostIntelligent() {
        // given
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 10);
        human2.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        world.addCreature(human1);
        world.addCreature(human2);
        // when
        Creature winner = governanceService.conductElectionRound(world);
        // then
        assertEquals(human1, winner);
    }

    @Test
    void testConductElectionRoundExecutesConsequences() {
        // given
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 10);
        world.addCreature(human1);
        world.addCreature(human2);
        // when
        Creature winner = governanceService.conductElectionRound(world);
        // then
        assertTrue(winner == human1 || winner == human2);
        assertFalse(human1.isAlive());
    }

    @Test
    void testConductElectionRoundWithDolphinWinner() {
        // given
        human1.addAction(com.intelligence.domain.Action.PLEASANT, 5);
        dolphin1.addAction(com.intelligence.domain.Action.PLEASANT, 10);
        world.addCreature(human1);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        // when
        Creature winner = governanceService.conductElectionRound(world);
        // then
        assertEquals(dolphin1, winner);
        assertFalse(dolphin2.isAlive());
    }

    @Test
    void testCanConductNextRoundWithAliveCreatures() {
        // given
        // when
        world.addCreature(human1);
        world.addCreature(dolphin1);
        // then
        assertTrue(governanceService.canConductNextRound(world));
    }

    @Test
    void testCanConductNextRoundWithEmptyWorld() {
        // given
        // when
        // then
        assertFalse(governanceService.canConductNextRound(world));
    }

    @Test
    void testConductElectionRoundWithSingleCreature() {
        world.addCreature(human1);
        
        Creature winner = governanceService.conductElectionRound(world);
        assertEquals(human1, winner);
        assertTrue(human1.isAlive());
    }

    @Test
    void testCanConductNextRoundAfterRound() {
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 10);
        world.addCreature(human1);
        world.addCreature(human2);
        
        assertTrue(governanceService.canConductNextRound(world));
        
        governanceService.conductElectionRound(world);
        
        assertTrue(governanceService.canConductNextRound(world));
    }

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