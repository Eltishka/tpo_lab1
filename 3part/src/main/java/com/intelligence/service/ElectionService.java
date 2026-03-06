package com.intelligence.service;

import com.intelligence.domain.*;

import java.util.*;
import java.util.stream.Collectors;

public class ElectionService {
    private final HumanIntelligenceComparator humanComparator;
    private final DolphinIntelligenceComparator dolphinComparator;

    public ElectionService() {
        this.humanComparator = new HumanIntelligenceComparator();
        this.dolphinComparator = new DolphinIntelligenceComparator();
    }

    public Creature conductElection(World world) {
        List<Creature> aliveCreatures = world.getAliveCreatures();
        
        if (aliveCreatures.isEmpty()) {
            throw new IllegalArgumentException("Нет живых существ для проведения выборов");
        }

        Map<Creature, Integer> voteCount = new HashMap<>();
        
        for (Creature voter : aliveCreatures) {
            Creature mostIntelligentForVoter = selectMostIntelligentForVoter(voter, aliveCreatures);
            voteCount.put(mostIntelligentForVoter, voteCount.getOrDefault(mostIntelligentForVoter, 0) + 1);
        }

        int maxVotes = voteCount.values().stream()
            .max(Integer::compareTo)
            .orElseThrow(() -> new IllegalArgumentException("Не удалось определить победителя"));

        List<Creature> winners = voteCount.entrySet().stream()
            .filter(entry -> entry.getValue() == maxVotes)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());

        if (winners.size() == 1) {
            return winners.get(0);
        } else {
            Random random = new Random();
            return winners.get(random.nextInt(winners.size()));
        }
    }

    public boolean canConductElection(World world) {
        return !world.getAliveCreatures().isEmpty();
    }

    private Creature selectMostIntelligentForVoter(Creature voter, List<Creature> candidates) {
        if (voter instanceof Human) {
            return candidates.stream()
                .max(humanComparator)
                .orElseThrow(() -> new IllegalArgumentException("Не удалось определить самого умного"));
        } else if (voter instanceof Dolphin) {
            return candidates.stream()
                .max(dolphinComparator)
                .orElseThrow(() -> new IllegalArgumentException("Не удалось определить самого умного"));
        } else {
            throw new IllegalArgumentException("Неизвестный тип существа: " + voter.getClass().getSimpleName());
        }
    }
}