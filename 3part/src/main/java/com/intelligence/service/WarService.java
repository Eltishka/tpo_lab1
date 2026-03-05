package com.intelligence.service;

import com.intelligence.domain.Creature;
import com.intelligence.domain.Dolphin;
import com.intelligence.domain.Human;
import com.intelligence.domain.World;

import java.util.List;
import java.util.Random;

public class WarService {
    private final Random random;

    public WarService() {
        this.random = new Random();
    }

    public void executeConsequences(World world, Creature winner) {
        if (winner instanceof Human) {
            executeHumanWins(world, (Human) winner);
        } else if (winner instanceof Dolphin) {
            executeDolphinWins(world, (Dolphin) winner);
        }
    }

    private void executeHumanWins(World world, Human winner) {
        List<Human> aliveHumans = world.getAliveHumans();
        if (aliveHumans.size() > 1) {
            world.killCreature(winner);
        }
    }

    private void executeDolphinWins(World world, Dolphin winner) {
        List<Human> aliveHumans = world.getAliveHumans();
        List<Dolphin> aliveDolphins = world.getAliveDolphins();

        if (!aliveHumans.isEmpty()) {
            List<Dolphin> dolphinsForKilling = new java.util.ArrayList<>(aliveDolphins);
            dolphinsForKilling.remove(winner);
            
            int dolphinsToKill = Math.min(2, dolphinsForKilling.size());
            
            for (int i = 0; i < dolphinsToKill; i++) {
                Dolphin dolphinToKill = getRandomDolphin(dolphinsForKilling);
                if (dolphinToKill != null) {
                    world.killCreature(dolphinToKill);
                    dolphinsForKilling.remove(dolphinToKill);
                }
            }
        }
    }

    private Dolphin getRandomDolphin(List<Dolphin> dolphins) {
        if (dolphins.isEmpty()) {
            return null;
        }
        return dolphins.get(random.nextInt(dolphins.size()));
    }

    public boolean shouldContinueElections(World world) {
        return world.getAliveCount() > 0;
    }
}