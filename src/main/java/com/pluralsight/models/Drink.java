package com.pluralsight.models;

import com.pluralsight.enums.DrinkSize;

import java.math.BigDecimal;

public class Drink implements OrderItem {
    // Properties
    private final DrinkSize size;
    private final String flavor;

    // Constructor
    public Drink(DrinkSize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    // Methods
    @Override
    public String getDescription() {
        // Example: "medium cola"
        return size + " " + flavor;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;
        switch (size) {
            case SMALL -> price = new BigDecimal("2.00");
            case MEDIUM -> price = new BigDecimal("2.50");
            case LARGE -> price = new BigDecimal("3.00");
        }
        return price;
    }
}
