package com.example.lab;

import java.util.Objects;

public class Door {
    private boolean open;
    private boolean locked;

    public Door(boolean open, boolean locked) {
        this.open = open;
        this.locked = locked;
    }

    public void open() {
        if (!locked) {
            open = true;
        }
    }

    public void close() {
        open = false;
    }

    public void unlock() {
        locked = false;
    }

    public boolean isOpen() {
        return open;
    }

    public boolean isLocked() {
        return locked;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Door other = (Door) obj;

        return open == other.open
                && locked == other.locked;
    }

    @Override
    public int hashCode() {
        return Objects.hash(open, locked);
    }

    @Override
    public String toString() {
        return "Door{" +
                "open=" + open +
                ", locked=" + locked +
                '}';
    }
}
