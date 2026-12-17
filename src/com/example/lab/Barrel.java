package com.example.lab;

public class Barrel extends Container {

    public Barrel(Position position, double volume) {
        super(position, volume);
    }

    public void roll() {
        move();
    }

    @Override
    public String describe() {
        return "Бочка";
    }
}
