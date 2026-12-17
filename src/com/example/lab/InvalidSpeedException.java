package com.example.lab;

public class InvalidSpeedException extends RuntimeException {
    private final double speed;

    public InvalidSpeedException(double speed) {
        this.speed = speed;
    }

    @Override
    public String getMessage() {
        return "Недопустимая скорость: " + speed;
    }
}