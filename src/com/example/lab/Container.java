package com.example.lab;

import java.util.Objects;

public abstract class Container extends Item implements Movable {
    private double volume;
    private MovementState state;

    public Container(Position position, double volume) {
        super(position);
        this.volume = volume;
        this.state = MovementState.STOPPED;
    }

    public double getVolume() {
        return volume;
    }

    public MovementState getState() {
        return state;
    }

    @Override
    public void move() {
        state = MovementState.MOVING;
    }

    @Override
    public void stop() {
        state = MovementState.STOPPED;
    }

    public boolean isMoving() {
        return state == MovementState.MOVING;
    }

    @Override
    public abstract String describe();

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

        Container other = (Container) obj;

        return Double.compare(volume, other.volume) == 0
                && state == other.state;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), volume, state);
    }

    @Override
    public String toString() {
        return "Container{" +
                "position=" + getPosition() +
                ", volume=" + volume +
                ", state=" + state +
                '}';
    }
}


