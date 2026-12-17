package com.example.lab;

public class Bottle extends Container {

    public Bottle(Position position, double volume) {
        super(position, volume);
    }

    @Override
    public String describe() {
        return "Бутылка";
    }
}

