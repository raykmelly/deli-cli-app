package com.pluralsight.models;

import java.math.BigDecimal;

public class Chips implements OrderItem {
    // Properties
    private final String type;

    // Constructor
    public Chips(String type) {
        this.type = type;
    }

    // Methods
    @Override
    public String getDescription() {
        // Example: "bbq chips"
        return type + " chips";
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }
}
