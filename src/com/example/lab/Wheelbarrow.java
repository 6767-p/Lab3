package com.example.lab;

import java.util.Objects;

public class Wheelbarrow implements Movable {
    private double speed;
    private MovementState state;

    public Wheelbarrow(double speed) {
        if (speed < 0) {
            throw new InvalidSpeedException(speed);
        }

        this.speed = speed;

        if (speed > 0) {
            this.state = MovementState.MOVING;
        } else {
            this.state = MovementState.STOPPED;
        }
    }

    @Override
    public void move() {
        state = MovementState.MOVING;
    }

    @Override
    public void stop() {
        speed = 0;
        state = MovementState.STOPPED;
    }

    public void slowDown(double amount) {
        double newSpeed = speed - amount;

        if (newSpeed < 0) {
            throw new InvalidSpeedException(newSpeed);
        }

        speed = newSpeed;

        if (speed == 0) {
            state = MovementState.STOPPED;
        }
    }

    public double getSpeed() {
        return speed;
    }

    public MovementState getState() {
        return state;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Wheelbarrow other = (Wheelbarrow) obj;

        return Double.compare(speed, other.speed) == 0
                && state == other.state;
    }

    @Override
    public int hashCode() {
        return Objects.hash(speed, state);
    }

    @Override
    public String toString() {
        return "Wheelbarrow{" +
                "speed=" + speed +
                ", state=" + state +
                '}';
    }
}
