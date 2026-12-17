package com.example.lab;

import java.util.Objects;

public class Duke extends Character {
    private int curiosity;

    public Duke(String name, int energy, Mood mood, int curiosity) {
        super(name, energy, mood);
        this.curiosity = curiosity;
    }

    public int getCuriosity() {
        return curiosity;
    }

    public void stop(Wheelbarrow wheelbarrow) {
        wheelbarrow.stop();
    }

    public Passage searchPassage(Scene scene) {
        curiosity++;
        setMood(Mood.CURIOUS);

        return scene.findPassage();
    }

    public void inspectDoor(Door door) {
        curiosity++;
        setMood(Mood.CURIOUS);
    }

    @Override
    public void react() {
        if (getMood() == Mood.CURIOUS) {
            curiosity++;
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        if (!super.equals(obj)) {
            return false;
        }

        Duke other = (Duke) obj;

        return curiosity == other.curiosity;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), curiosity);
    }

    @Override
    public String toString() {
        return "Duke{" +
                "name='" + getName() + '\'' +
                ", energy=" + getEnergy() +
                ", mood=" + getMood() +
                ", curiosity=" + curiosity +
                '}';
    }
}
