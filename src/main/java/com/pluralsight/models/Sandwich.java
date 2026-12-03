package com.pluralsight.models;

import com.pluralsight.enums.BreadType;
import com.pluralsight.enums.SandwichSize;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Sandwich implements OrderItem{
    // Parameters
    private SandwichSize size;
    private BreadType breadType;
    private ArrayList<Topping> toppings;
    private boolean toasted;

    // Constructor
    public Sandwich(SandwichSize size, BreadType breadType, ArrayList<Topping> toppings, boolean toasted) {
        this.size = size;
        this.breadType = breadType;
        this.toppings = toppings;
        this.toasted = toasted;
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

}
