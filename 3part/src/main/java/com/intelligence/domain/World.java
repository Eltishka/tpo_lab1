package com.intelligence.domain;

import java.util.*;
import java.util.stream.Collectors;

public class World {
    private final List<Creature> creatures;

    public World() {
        this.creatures = new ArrayList<>();
    }

    public void addCreature(Creature creature) {
        if (creature != null && creature.isAlive()) {
            this.creatures.add(creature);
        }
    }

    public List<Creature> getAliveCreatures() {
        return creatures.stream()
            .filter(Creature::isAlive)
            .collect(Collectors.toList());
    }

    public List<Human> getAliveHumans() {
        return creatures.stream()
            .filter(c -> c instanceof Human && c.isAlive())
            .map(c -> (Human) c)
            .collect(Collectors.toList());
    }

    public List<Dolphin> getAliveDolphins() {
        return creatures.stream()
            .filter(c -> c instanceof Dolphin && c.isAlive())
            .map(c -> (Dolphin) c)
            .collect(Collectors.toList());
    }

    public int getAliveCount() {
        return (int) creatures.stream()
            .filter(Creature::isAlive)
            .count();
    }

    public void killCreature(Creature creature) {
        if (creature != null) {
            creature.kill();
        }
    }

    public static Creature getRandomCreature(List<? extends Creature> creatures) {
        if (creatures.isEmpty()) {
            return null;
        }
        Random random = new Random();
        return creatures.get(random.nextInt(creatures.size()));
    }

    @Override
    public String toString() {
        return "World{" +
                "alive=" + getAliveCount() +
                ", humans=" + getAliveHumans().size() +
                ", dolphins=" + getAliveDolphins().size() +
                '}';
    }
}