package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Sandwich implements OrderItem{
    // Parameters
    private int size;
    private String breadType;
    private ArrayList<Topping> toppings;
    private boolean toasted;

    // Constructor
    public Sandwich(int size, String breadType) {
        this.size = size;
        this.breadType = breadType;
        this.toppings = new ArrayList<Topping>();
        this.toasted = false;
    }

    // Methods
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }

    @Override
    public String getDescription() {
        return null;
    }

    // Getters and setters
    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }
}
