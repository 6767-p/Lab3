package com.example.lab;

public class Passage {
    private boolean blocked;
    private Door door;

    public Passage(boolean blocked, Door door) {
        this.blocked = blocked;
        this.door = door;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public void enter() throws PassageBlockedException {
        if (blocked) {
            throw new PassageBlockedException("вход невозможен");
        }
    }

    public Door getDoor() {
        return door;
    }
}