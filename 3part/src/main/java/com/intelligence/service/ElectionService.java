package com.intelligence.service;

import com.intelligence.domain.Creature;
import com.intelligence.domain.IntelligenceComparator;
import com.intelligence.domain.World;

import java.util.List;
import java.util.Optional;

public class ElectionService {
    private final IntelligenceComparator comparator;

    public ElectionService() {
        this.comparator = new IntelligenceComparator();
    }

    public Creature conductElection(World world) {
        List<Creature> aliveCreatures = world.getAliveCreatures();
        
        if (aliveCreatures.isEmpty()) {
            throw new IllegalArgumentException("Нет живых существ для проведения выборов");
        }

        Creature mostIntelligent = aliveCreatures.stream()
            .max(comparator)
            .orElseThrow(() -> new IllegalArgumentException("Не удалось определить самого умного"));

        return mostIntelligent;
    }

    public boolean canConductElection(World world) {
        return !world.getAliveCreatures().isEmpty();
    }
}