package com.example.lab;

public class SmallBarrel extends Container {

    public SmallBarrel(Position position, double volume) {
        super(position, volume);
    }

    public void roll() {
        move();
    }

    @Override
    public String describe() {
        return "Бочонок";
    }
}