package com.intelligence.domain;

import java.util.Comparator;

public class IntelligenceComparator implements Comparator<Creature> {

    @Override
    public int compare(Creature creature1, Creature creature2) {
        return Integer.compare(
            creature1.calculateIntelligence(),
            creature2.calculateIntelligence()
        );
    }
}