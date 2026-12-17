package com.example.lab;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Scene {
    private ArrayList<Container> containers;
    private Passage passage;

    public Scene(Passage passage) {
        this.containers = new ArrayList<>();
        this.passage = passage;
    }

    public void addContainer(Container container) {
        containers.add(container);
    }

    public List<Container> getContainers() {
        return List.copyOf(containers);
    }

    public Passage findPassage() {
        return passage;
    }

    public void generateContainers(int count, Random random) {
        for (int i = 0; i < count; i++) {
            int type = random.nextInt(5);

            Position position = new Position(1, i + 1);

            switch (type) {
                case 0 -> addContainer(
                        new Barrel(position, 50.0)
                );

                case 1 -> addContainer(
                        new SmallBarrel(position, 20.0)
                );

                case 2 -> addContainer(
                        new TinyBarrel(position, 10.0)
                );

                case 3 -> addContainer(
                        new Bottle(position, 1.5)
                );

                case 4 -> addContainer(
                        new Flask(position, 0.75)
                );
            }
        }
    }
}
