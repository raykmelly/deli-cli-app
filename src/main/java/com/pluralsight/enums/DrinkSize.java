package com.pluralsight.enums;

public enum DrinkSize {
    SMALL, MEDIUM, LARGE;

    @Override
    public String toString() {
        return name().toLowerCase();     // prints "small"
    }
}
