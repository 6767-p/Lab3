package com.example.lab;

import java.util.Random;

public class Scenario {
    private final Random random;

    public Scenario(long seed) {
        this.random = new Random(seed);
    }

    public void run() {
        boolean doorOpen = random.nextBoolean();
        boolean doorLocked;

        if (doorOpen) {
            doorLocked = false;
        } else {
            doorLocked = random.nextBoolean();
        }

        Door door = new Door(doorOpen, doorLocked);

        boolean blocked = random.nextBoolean();
        Passage passage = new Passage(blocked, door);

        Scene scene = new Scene(passage);
        scene.generateContainers(5, random);

        Duke duke = new Duke(
                "Duke",
                100,
                Mood.CALM,
                5
        );

        Baron baron = new Baron(
                "Baron",
                100,
                Mood.CALM
        );

        double initialSpeed = 5.0 + random.nextInt(6);

        Wheelbarrow wheelbarrow =
                new Wheelbarrow(initialSpeed);

        System.out.println("=== НАЧАЛО СЦЕНАРИЯ ===");

        System.out.println();
        System.out.println("Начальное состояние объектов:");

        System.out.println("Герцог: " + duke);
        System.out.println("Барон: " + baron);
        System.out.println("Тачка: " + wheelbarrow);
        System.out.println("Дверь: " + door);

        System.out.println();
        System.out.println("Ёмкости в сцене:");

        for (Container container : scene.getContainers()) {
            System.out.println(
                    container.describe() + ": " + container
            );
        }

        System.out.println();
        System.out.println("Ёмкости начинают двигаться.");

        for (Container container : scene.getContainers()) {
            container.move();
        }

        System.out.println(
                "Состояние ёмкостей после начала движения:"
        );

        for (Container container : scene.getContainers()) {
            System.out.println(
                    container.describe() + ": " + container
            );
        }

        System.out.println();
        System.out.println(
                "Барон наблюдает за движущимися ёмкостями."
        );

        baron.observe(scene.getContainers());

        System.out.println(
                "Состояние Барона после наблюдения: "
                        + baron
        );

        baron.react();

        System.out.println(
                "Состояние Барона после реакции: "
                        + baron
        );

        System.out.println();
        System.out.println("Тачка начинает замедляться.");

        try {
            wheelbarrow.slowDown(3.0);

            System.out.println(
                    "После первого замедления: "
                            + wheelbarrow
            );

            wheelbarrow.slowDown(3.0);

            System.out.println(
                    "После второго замедления: "
                            + wheelbarrow
            );

            wheelbarrow.slowDown(4.0);

            System.out.println(
                    "После третьего замедления: "
                            + wheelbarrow
            );

        } catch (InvalidSpeedException e) {
            System.out.println(
                    "Ошибка скорости: " + e.getMessage()
            );
        }

        System.out.println();
        System.out.println("Герцог останавливает тачку.");

        duke.stop(wheelbarrow);

        System.out.println(
                "Состояние тачки после остановки: "
                        + wheelbarrow
        );

        System.out.println();
        System.out.println("Герцог начинает искать проход.");

        Passage foundPassage =
                duke.searchPassage(scene);

        System.out.println(
                "Состояние Герцога после поиска прохода: "
                        + duke
        );

        System.out.println();
        System.out.println(
                "Герцог пытается войти в проход."
        );

        try {
            foundPassage.enter();

            System.out.println(
                    "Проход свободен. Герцог вошёл."
            );

            Door foundDoor = foundPassage.getDoor();

            duke.inspectDoor(foundDoor);

            System.out.println(
                    "Герцог заметил дверь."
            );

            System.out.println(
                    "Начальное состояние двери: "
                            + foundDoor
            );

            if (foundDoor.isLocked()) {
                System.out.println("Дверь заперта.");

                foundDoor.unlock();

                System.out.println(
                        "Герцог отпер дверь."
                );
            }

            if (!foundDoor.isOpen()) {
                foundDoor.open();

                System.out.println(
                        "Герцог открыл дверь."
                );
            }

            System.out.println(
                    "Итоговое состояние двери: "
                            + foundDoor
            );

            System.out.println(
                    "Итоговое состояние Герцога: "
                            + duke
            );

        } catch (PassageBlockedException e) {
            System.out.println(e.getMessage());

            System.out.println(
                    "Герцог не смог пройти дальше."
            );
        }

        System.out.println();
        System.out.println("=== КОНЕЦ СЦЕНАРИЯ ===");
    }
}

