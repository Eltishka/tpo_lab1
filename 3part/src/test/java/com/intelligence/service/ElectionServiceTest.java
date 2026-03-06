package com.intelligence.service;

import com.intelligence.domain.Creature;
import com.intelligence.domain.Dolphin;
import com.intelligence.domain.Human;
import com.intelligence.domain.World;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ElectionService Tests")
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

    @DisplayName("Given: empty world, When: conductElection called, Then: should throw IllegalArgumentException")
    @Test
    void testConductElectionWithEmptyWorld() {
        assertThrows(IllegalArgumentException.class, () -> electionService.conductElection(world));
    }

    @DisplayName("Given: world with one creature, When: conductElection called, Then: should return that creature")
    @Test
    void testConductElectionWithOneCreature() {
        world.addCreature(human1);
        
        Creature winner = electionService.conductElection(world);
        assertEquals(human1, winner);
    }

    @DisplayName("Given: world with humans with different intelligence, When: conductElection called, Then: should return most intelligent")
    @Test
    void testConductElectionReturnsMostIntelligent() {
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 10);
        human2.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        world.addCreature(human1);
        world.addCreature(human2);
        
        Creature winner = electionService.conductElection(world);
        assertEquals(human1, winner);
    }

    @DisplayName("Given: world with human and dolphin, When: conductElection called, Then: each votes for own species preference")
    @Test
    void testConductElectionWithMixedCreatures() {
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 8);
        dolphin1.addAction(com.intelligence.domain.Action.PLEASANT, 10);
        world.addCreature(human1);
        world.addCreature(dolphin1);
        
        Creature winner = electionService.conductElection(world);
        assertTrue(winner == human1 || winner == dolphin1, "Winner should be either human1 or dolphin1");
    }

    @DisplayName("Given: world with creatures of equal intelligence, When: conductElection called, Then: should return one of them")
    @Test
    void testConductElectionWithEqualIntelligence() {
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        human2.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        world.addCreature(human1);
        world.addCreature(human2);
        
        Creature winner = electionService.conductElection(world);
        assertTrue(winner == human1 || winner == human2);
    }

    @DisplayName("Given: empty world, When: canConductElection called, Then: should return false")
    @Test
    void testCanConductElectionWithEmptyWorld() {
        assertFalse(electionService.canConductElection(world));
    }

    @DisplayName("Given: world with creatures, When: canConductElection called, Then: should return true")
    @Test
    void testCanConductElectionWithCreatures() {
        world.addCreature(human1);
        
        assertTrue(electionService.canConductElection(world));
    }

    @DisplayName("Given: world with only dead creatures, When: canConductElection called, Then: should return false")
    @Test
    void testCanConductElectionWithOnlyDeadCreatures() {
        world.addCreature(human1);
        human1.kill();
        
        assertFalse(electionService.canConductElection(world));
    }

    @DisplayName("Given: world with negative intelligence creatures, When: conductElection called, Then: should return least negative")
    @Test
    void testConductElectionWithNegativeIntelligence() {
        human1.addAction(com.intelligence.domain.Action.PLEASANT, 3);
        human2.addAction(com.intelligence.domain.Action.PLEASANT, 7);
        world.addCreature(human1);
        world.addCreature(human2);
        
        Creature winner = electionService.conductElection(world);
        assertEquals(human1, winner);
    }

    @DisplayName("Given: 3 humans where one is clearly most intelligent, When: conductElection called, Then: that creature should win (all vote for him)")
    @Test
    void testConductElectionWithUnanimousVote() {
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 20);
        human2.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        Human human3 = new Human("human-3");
        human3.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 3);
        
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(human3);
        
        Creature winner = electionService.conductElection(world);
        
        assertEquals(human1, winner);
    }

    @DisplayName("Given: multiple creatures with equal maximum intelligence, When: conductElection called, Then: one of them should be selected")
    @Test
    void testConductElectionWithMultipleMaxIntelligence() {
        Human human3 = new Human("human-3");
        
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        human2.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        human3.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 5);
        
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(human3);
        
        Creature winner = electionService.conductElection(world);
        
        assertTrue(winner == human1 || winner == human2 || winner == human3);
    }

    @DisplayName("Given: world with humans having different intelligence, When: conductElection called, Then: all vote for most intelligent")
    @Test
    void testConductElectionAllVoteForMostIntelligent() {
        Human human3 = new Human("human-3");
        
        human1.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 15);
        human2.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 8);
        human3.addAction(com.intelligence.domain.Action.TECHNOLOGICAL, 10);
        
        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(human3);
        
        Creature winner = electionService.conductElection(world);
        
        assertEquals(human1, winner);
    }
}