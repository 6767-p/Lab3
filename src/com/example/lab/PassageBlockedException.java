package com.example.lab;

public class PassageBlockedException extends Exception {
    private final String reason;

    public PassageBlockedException(String reason) {
        this.reason = reason;
    }

    @Override
    public String getMessage() {
        return "Проход заблокирован: " + reason;
    }
}