package com.intelligence.domain;

import java.util.Comparator;

/**
 * Интерфейс для сравнения интеллекта существ по разным системам ценностей
 */
public interface IntelligenceComparator extends Comparator<Creature> {

    /**
     * Сравнивает двух существ по интеллекту в соответствии с системой ценностей
     */
    @Override
    int compare(Creature creature1, Creature creature2);
}