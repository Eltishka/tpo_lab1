package com.intelligence.domain;

public class Human extends Creature {

    public Human(String id) {
        super(id);
    }

    @Override
    public int calculateIntelligence() {
        return getActionCount(Action.TECHNOLOGICAL) - getActionCount(Action.PLEASANT);
    }
}