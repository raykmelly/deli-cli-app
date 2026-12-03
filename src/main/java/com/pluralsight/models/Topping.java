package com.pluralsight.models;

import com.pluralsight.enums.SandwichSize;

import java.math.BigDecimal;

public abstract class Topping {
    // Parameters
    private String name;
    private boolean extra;

    // Constructor
    public Topping(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    // Methods
    public abstract BigDecimal getPrice(SandwichSize size);

    // Getters & Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }
}
