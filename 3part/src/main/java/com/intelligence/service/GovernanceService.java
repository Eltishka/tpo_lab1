package com.intelligence.service;

import com.intelligence.domain.Creature;
import com.intelligence.domain.World;

public class GovernanceService {
    private final ElectionService electionService;
    private final WarService warService;

    public GovernanceService() {
        this.electionService = new ElectionService();
        this.warService = new WarService();
    }

    public Creature conductElectionRound(World world) {
        Creature winner = electionService.conductElection(world);
        warService.executeConsequences(world, winner);
        return winner;
    }

    public boolean canConductNextRound(World world) {
        return electionService.canConductElection(world);
    }
}