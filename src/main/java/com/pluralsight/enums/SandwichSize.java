package com.pluralsight.enums;

public enum SandwichSize {
    FOUR_INCH(4), EIGHT_INCH(8), TWELVE_INCH(12);

    private final int inches;

    SandwichSize(int inches) {            // constructor, runs once per constant
        this.inches = inches;
    }

    public int getInches() {
        return inches;
    }

    @Override
    public String toString() {
        return inches + "\"";             // prints 4" / 8" / 12"
    }
}
