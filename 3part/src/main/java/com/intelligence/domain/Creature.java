package com.intelligence.domain;

import java.util.HashMap;
import java.util.Map;

public abstract class Creature {
    private final String id;
    private final Map<Action, Integer> actions;
    private boolean alive;

    public Creature(String id) {
        this.id = id;
        this.actions = new HashMap<>();
        this.actions.put(Action.PLEASANT, 0);
        this.actions.put(Action.TECHNOLOGICAL, 0);
        this.alive = true;
    }

    public void addAction(Action action, int count) {
        this.actions.put(action, this.actions.get(action) + count);
    }

    public int getActionCount(Action action) {
        return this.actions.getOrDefault(action, 0);
    }

    public abstract int calculateIntelligence();

    public String getId() {
        return id;
    }

    public boolean isAlive() {
        return alive;
    }

    public void kill() {
        this.alive = false;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "{" +
                "id='" + id + '\'' +
                ", pleasant=" + getActionCount(Action.PLEASANT) +
                ", technological=" + getActionCount(Action.TECHNOLOGICAL) +
                ", alive=" + alive +
                '}';
    }
}