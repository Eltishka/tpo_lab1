package com.intelligence.demo;

import com.intelligence.domain.*;
import com.intelligence.service.GovernanceService;

/**
 * Демонстрационный класс для показа работы системы сравнения интеллекта.
 * Имитирует выборы самого умного существа в мире с людьми и дельфинами.
 */
public class IntelligenceDemo {

    public static void main(String[] args) {
        System.out.println("=== Демонстрация системы сравнения интеллекта ===");
        System.out.println("По мотивам \"Автостопом по Галактике\" Дугласа Адамса\n");

        // Сценарий 1: Люди победили
        System.out.println("\n--- Сценарий 1: Люди больше верят в технологии ---");
        demonstrateHumanDominance();

        // Сценарий 2: Дельфины победили
        System.out.println("\n--- Сценарий 2: Дельфины больше верят в развлечения ---");
        demonstrateDolphinDominance();

        // Сценарий 3: Борьба за власть
        System.out.println("\n--- Сценарий 3: Сложная политическая борьба ---");
        demonstrateComplexPolitics();

        // Сценарий 4: Только дельфины
        System.out.println("\n--- Сценарий 4: Мир, где остались только дельфины ---");
        demonstrateDolphinsOnly();
    }

    /**
     * Сценарий 1: Люди считают себя умнее из-за технологий.
     */
    private static void demonstrateHumanDominance() {
        World world = new World();
        Human human1 = new Human("Эдисон");
        Human human2 = new Human("Тесла");
        Dolphin dolphin1 = new Dolphin("Флиппер");

        // Люди создали много технологий
        human1.addAction(Action.TECHNOLOGICAL, 15);
        human1.addAction(Action.PLEASANT, 3);
        // Интеллект = 15 - 3 = 12

        human2.addAction(Action.TECHNOLOGICAL, 12);
        human2.addAction(Action.PLEASANT, 2);
        // Интеллект = 12 - 2 = 10

        // Дельфин любит развлечения
        dolphin1.addAction(Action.PLEASANT, 10);
        dolphin1.addAction(Action.TECHNOLOGICAL, 1);
        // Интеллект = 10 - 1 = 9

        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);

        System.out.println("Начальное состояние:");
        printWorldState(world);

        GovernanceService governance = new GovernanceService();

        System.out.println("\nРаунд 1 выборов:");
        Creature winner1 = governance.conductElectionRound(world);
        System.out.println("Победитель: " + winner1.getId() + " (интеллект = " + winner1.calculateIntelligence() + ")");
        System.out.println("Люди убивают победителя, т.к. он человек и есть другие люди!");
        printWorldState(world);
    }

    /**
     * Сценарий 2: Дельфины считают себя умнее из-за развлечений.
     */
    private static void demonstrateDolphinDominance() {
        World world = new World();
        Dolphin dolphin1 = new Dolphin("Дельфис");
        Dolphin dolphin2 = new Dolphin("Флипис");
        Human human1 = new Human("Ньютон");

        // Дельфины много развлекаются
        dolphin1.addAction(Action.PLEASANT, 18);
        dolphin1.addAction(Action.TECHNOLOGICAL, 2);
        // Интеллект = 18 - 2 = 16

        dolphin2.addAction(Action.PLEASANT, 10);
        dolphin2.addAction(Action.TECHNOLOGICAL, 1);
        // Интеллект = 10 - 1 = 9

        // Человек создал технологии
        human1.addAction(Action.TECHNOLOGICAL, 8);
        human1.addAction(Action.PLEASANT, 1);
        // Интеллект = 8 - 1 = 7

        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        world.addCreature(human1);

        System.out.println("Начальное состояние:");
        printWorldState(world);

        GovernanceService governance = new GovernanceService();

        System.out.println("\nРаунд 1 выборов:");
        Creature winner1 = governance.conductElectionRound(world);
        System.out.println("Победитель: " + winner1.getId() + " (интеллект = " + winner1.calculateIntelligence() + ")");
        System.out.println("Дельфин победил! Люди мстят, убивая 2 дельфинов!");
        printWorldState(world);
    }

    /**
     * Сценарий 3: Сложная политическая борьба с множественными раундами.
     */
    private static void demonstrateComplexPolitics() {
        World world = new World();
        Human human1 = new Human("Архимед");
        Human human2 = new Human("Galileo");
        Dolphin dolphin1 = new Dolphin("Дельфос");
        Dolphin dolphin2 = new Dolphin("Морской король");
        Dolphin dolphin3 = new Dolphin("Ирис");

        // Люди
        human1.addAction(Action.TECHNOLOGICAL, 12);
        human1.addAction(Action.PLEASANT, 2);
        // Интеллект = 10

        human2.addAction(Action.TECHNOLOGICAL, 11);
        human2.addAction(Action.PLEASANT, 1);
        // Интеллект = 10

        // Дельфины
        dolphin1.addAction(Action.PLEASANT, 14);
        dolphin1.addAction(Action.TECHNOLOGICAL, 1);
        // Интеллект = 13

        dolphin2.addAction(Action.PLEASANT, 9);
        dolphin2.addAction(Action.TECHNOLOGICAL, 1);
        // Интеллект = 8

        dolphin3.addAction(Action.PLEASANT, 7);
        dolphin3.addAction(Action.TECHNOLOGICAL, 0);
        // Интеллект = 7

        world.addCreature(human1);
        world.addCreature(human2);
        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        world.addCreature(dolphin3);

        System.out.println("Начальное состояние:");
        printWorldState(world);

        GovernanceService governance = new GovernanceService();
        int round = 0;

        while (governance.canConductNextRound(world) && world.getAliveCount() > 1 && round < 5) {
            round++;
            System.out.println("\n--- Раунд " + round + " выборов ---");
            Creature winner = governance.conductElectionRound(world);
            System.out.println("Победитель: " + winner.getId() + 
                             " (" + (winner instanceof Human ? "Человек" : "Дельфин") + ")" +
                             " - интеллект = " + winner.calculateIntelligence());
            printWorldState(world);
        }

        if (world.getAliveCount() == 1) {
            Creature lastSurvivor = world.getAliveCreatures().get(0);
            System.out.println("\n🏆 ФИНАЛ: Остался только " + lastSurvivor.getId() + 
                             " (" + (lastSurvivor instanceof Human ? "Человек" : "Дельфин") + ")");
        }
    }

    /**
     * Сценарий 4: Мир только с дельфинами - они не убивают друг друга.
     */
    private static void demonstrateDolphinsOnly() {
        World world = new World();
        Dolphin dolphin1 = new Dolphin("Луна");
        Dolphin dolphin2 = new Dolphin("Волна");
        Dolphin dolphin3 = new Dolphin("Ветер");

        dolphin1.addAction(Action.PLEASANT, 12);
        dolphin2.addAction(Action.PLEASANT, 10);
        dolphin3.addAction(Action.PLEASANT, 8);

        world.addCreature(dolphin1);
        world.addCreature(dolphin2);
        world.addCreature(dolphin3);

        System.out.println("Начальное состояние:");
        printWorldState(world);

        GovernanceService governance = new GovernanceService();

        System.out.println("\nПроводим несколько раундов выборов...");
        for (int i = 1; i <= 3; i++) {
            System.out.println("\nРаунд " + i + ":");
            Creature winner = governance.conductElectionRound(world);
            System.out.println("Победитель: " + winner.getId());
            System.out.println("Дельфины не убивают друг друга - все живы!");
            printWorldState(world);
        }
    }

    /**
     * Выводит состояние мира.
     */
    private static void printWorldState(World world) {
        System.out.println("\nТекущее состояние мира:");
        System.out.println("Всего живых существ: " + world.getAliveCount());
        
        System.out.println("\nЛюди:");
        for (Human human : world.getAliveHumans()) {
            System.out.println("  - " + human.getId() + 
                             " | Технологии: " + human.getActionCount(Action.TECHNOLOGICAL) +
                             " | Развлечения: " + human.getActionCount(Action.PLEASANT) +
                             " | Интеллект: " + human.calculateIntelligence());
        }
        if (world.getAliveHumans().isEmpty()) {
            System.out.println("  [Нет живых людей]");
        }

        System.out.println("\nДельфины:");
        for (Dolphin dolphin : world.getAliveDolphins()) {
            System.out.println("  - " + dolphin.getId() + 
                             " | Развлечения: " + dolphin.getActionCount(Action.PLEASANT) +
                             " | Технологии: " + dolphin.getActionCount(Action.TECHNOLOGICAL) +
                             " | Интеллект: " + dolphin.calculateIntelligence());
        }
        if (world.getAliveDolphins().isEmpty()) {
            System.out.println("  [Нет живых дельфинов]");
        }
    }
}
