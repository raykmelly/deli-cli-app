package com.pluralsight.enums;

public enum DrinkSize {
    SMALL, MEDIUM, LARGE;

    @Override
    public String toString() {
        // prints "small"
        return name().toLowerCase();
    }
}
