package com.example.lab;

public class Flask extends Container {

    public Flask(Position position, double volume) {
        super(position, volume);
    }

    @Override
    public String describe() {
        return "Фляжка";
    }
}