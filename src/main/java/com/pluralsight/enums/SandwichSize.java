package com.pluralsight.enums;

/*
[NEW COOL STUFF!]
-----------------------------------------------------------------------------------------------
An enum is a type with a fixed list of allowed values.
Variables of that type can only hold one of those values, and anything else won't compile.

(They can have a value, like in here, but they don't need to be instantiated. No "new" keyword
is needed. Was odd to me that it had a constructor)
 */

public enum SandwichSize {
    FOUR_INCH(4), EIGHT_INCH(8), TWELVE_INCH(12);

    private final int inches;

    // constructor, runs once per constant
    SandwichSize(int inches) {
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
