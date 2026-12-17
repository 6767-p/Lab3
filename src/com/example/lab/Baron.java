package com.example.lab;

import java.util.List;
import java.util.Objects;

public class Baron extends Character {
    private int sighCount;

    public Baron(String name, int energy, Mood mood) {
        super(name, energy, mood);
        this.sighCount = 0;
    }

    public int getSighCount() {
        return sighCount;
    }

    public void observe(List<Container> containers) {
        if (!containers.isEmpty()) {
            setMood(Mood.WORRIED);
        }
    }

    public void sigh() {
        sighCount++;
        loseEnergy(1);
    }

    @Override
    public void react() {
        if (getMood() == Mood.WORRIED) {
            sigh();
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

        Baron other = (Baron) obj;

        return sighCount == other.sighCount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), sighCount);
    }

    @Override
    public String toString() {
        return "Baron{" +
                "name='" + getName() + '\'' +
                ", energy=" + getEnergy() +
                ", mood=" + getMood() +
                ", sighCount=" + sighCount +
                '}';
    }
}
