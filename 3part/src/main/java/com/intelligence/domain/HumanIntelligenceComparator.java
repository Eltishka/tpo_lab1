package com.intelligence.domain;

public class HumanIntelligenceComparator implements IntelligenceComparator {

    @Override
    public int compare(Creature creature1, Creature creature2) {
        int intelligence1 = getHumanIntelligence(creature1);
        int intelligence2 = getHumanIntelligence(creature2);
        return Integer.compare(intelligence1, intelligence2);
    }

    private int getHumanIntelligence(Creature creature) {
        int technological = creature.getActionCount(Action.TECHNOLOGICAL);
        int pleasant = creature.getActionCount(Action.PLEASANT);
        return technological - pleasant;
    }
}