package com.example.lab;

public class TinyBarrel extends Container {

    public TinyBarrel(Position position, double volume) {
        super(position, volume);
    }

    public void roll() {
        move();
    }

    @Override
    public String describe() {
        return "Маленький бочонок";
    }
}