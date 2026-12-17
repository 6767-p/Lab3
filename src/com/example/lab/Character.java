package com.example.lab;

import java.util.Objects;

public abstract class Character {
    private String name;
    private int energy;
    private Mood mood;

    public Character(String name, int energy, Mood mood) {
        this.name = name;
        this.energy = energy;
        this.mood = mood;
    }

    public String getName() {
        return name;
    }

    public int getEnergy() {
        return energy;
    }

    public Mood getMood() {
        return mood;
    }

    public void loseEnergy(int amount) {
        energy = Math.max(0,energy - amount);
    }

    public void setMood(Mood mood) {
        this.mood = mood;
    }

    public abstract void react();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Character other = (Character) obj;

        return energy == other.energy
                && Objects.equals(name, other.name)
                && mood == other.mood;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, energy, mood);
    }

    @Override
    public String toString() {
        return "Character{" +
                "name='" + name + '\'' +
                ", energy=" + energy +
                ", mood=" + mood +
                '}';
    }
}

