package com.intelligence.service;

import com.intelligence.domain.Creature;
import com.intelligence.domain.Dolphin;
import com.intelligence.domain.Human;
import com.intelligence.domain.World;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ElectionServiceTest {
    private ElectionService electionService;
    private World world;
    private Human human1;
    private Human human2;
    private Dolphin dolphin1;

    @BeforeEach
    void setUp() {
        electionService = new ElectionService();
        world = new World();
        human1 = new Human("human-1");
        human2 = new Human("human-2");
        dolphin1 = new Dolphin("dolphin-1");
    }

    @Test
    void testConductElectionWithEmptyWorld() {
        // given
        // when
        // then
        assertThrows(IllegalArgumentException.class, () -> electionService.conductElection(world));
    }

    @Test
    void testConductElectionWithOneCreature() {
        // given
        world.addCreature(human1);
        // when
        Creature winner = electionService.conductElection(world);
        // then
        assertEquals(human1, winner);
    }

    @Test
    void testConductElectionReturnsMostIntelligent() {
        // given
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 10);
        human2.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        world.addCreature(human1);
        world.addCreature(human2);
        // when
        Creature winner = electionService.conductElection(world);
        // then
        assertEquals(human1, winner);
    }

    @Test
    void testConductElectionWithMixedCreatures() {
        // given
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 8);
        dolphin1.addAction(com.intelligence.domain.Action.PLEASANT, 10);
        world.addCreature(human1);
        world.addCreature(dolphin1);
        // when
        Creature winner = electionService.conductElection(world);
        // then
        assertTrue(winner == human1 || winner == dolphin1);
    }

    @Test
    void testConductElectionWithEqualIntelligence() {
        // given
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        human2.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        world.addCreature(human1);
        world.addCreature(human2);
        // when
        Creature winner = electionService.conductElection(world);
        // then
        assertTrue(winner == human1 || winner == human2);
    }

    @Test
    void testCanConductElectionWithEmptyWorld() {
        // given
        // when
        // then
        assertFalse(electionService.canConductElection(world));
    }

    @Test
    void testCanConductElectionWithCreatures() {
        // given
        world.addCreature(human1);
        // when
        // then
        assertTrue(electionService.canConductElection(world));
    }

    @Test
    void testCanConductElectionWithOnlyDeadCreatures() {
        // given
        world.addCreature(human1);
        human1.kill();
        // when
        // then
        assertFalse(electionService.canConductElection(world));
    }

    @Test
    void testConductElectionWithNegativeIntelligence() {
        // given
        human1.addAction(com.intelligence.domain.Action.PLEASANT, 3);
        human2.addAction(com.intelligence.domain.Action.PLEASANT, 7);
        world.addCreature(human1);
        world.addCreature(human2);
        // when
        Creature winner = electionService.conductElection(world);
        // then
        assertEquals(human1, winner);
    }

    @Test
    void testConductElectionWithUnanimousVote() {
        // given
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 20);
        human2.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        Human human3 = new Human("human-3");
        human3.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 3);
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(human3);
        // when
        Creature winner = electionService.conductElection(world);
        // then
        assertEquals(human1, winner);
    }

    @Test
    void testConductElectionWithMultipleMaxIntelligence() {
        // given
        Human human3 = new Human("human-3");
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        human2.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        human3.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(human3);
        // when
        Creature winner = electionService.conductElection(world);
        // then
        assertTrue(winner == human1 || winner == human2 || winner == human3);
    }

    @Test
    void testConductElectionAllVoteForMostIntelligent() {
        // given
        Human human3 = new Human("human-3");
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 15);
        human2.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 8);
        human3.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 10);
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(human3);
        // when
        Creature winner = electionService.conductElection(world);
        // then
        assertEquals(human1, winner);
    }
}