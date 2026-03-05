package com.intelligence.domain;

public class Dolphin extends Creature {

    public Dolphin(String id) {
        super(id);
    }

    @Override
    public int calculateIntelligence() {
        return getActionCount(Action.PLEASANT) - getActionCount(Action.TECHNOLOGICAL);
    }
}