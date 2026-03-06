package com.intelligence.domain;

public class DolphinIntelligenceComparator implements IntelligenceComparator {

    @Override
    public int compare(Creature creature1, Creature creature2) {
        int intelligence1 = getDolphinIntelligence(creature1);
        int intelligence2 = getDolphinIntelligence(creature2);
        return Integer.compare(intelligence1, intelligence2);
    }

    private int getDolphinIntelligence(Creature creature) {
        int pleasant = creature.getActionCount(Action.PLEASANT);
        int technological = creature.getActionCount(Action.TECHNOLOGICAL);
        return pleasant - technological;
    }
}