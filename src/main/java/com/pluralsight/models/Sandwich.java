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
    public Sandwich(SandwichSize size, BreadType breadType, boolean toasted) {
        this.size = size;
        this.breadType = breadType;
        this.toppings = new ArrayList<Topping>();
        this.toasted = toasted;
    }

    // Methods
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }
    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;
        // Get the base price of the sandwich
        switch (size){
            case FOUR_INCH -> price = new BigDecimal("5.50");
            case EIGHT_INCH -> price = new BigDecimal("7.00");
            case TWELVE_INCH -> price = new BigDecimal("8.50");
        }

        // Add on the toppings prices
        for (Topping topping : toppings) {
            price = price.add(topping.getPrice(size));
        }

        return price;
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder();

        // Header line: size, bread, and toasted status
        sb.append(size).append(" ").append(breadType).append(" sandwich");
        if (toasted) {
            sb.append(" (toasted)");
        }

        // One indented line per topping, marking the extras
        for (Topping topping : toppings) {
            sb.append("\n    - ").append(topping.getName());
            if (topping.isExtra()) {
                sb.append(" (extra)");
            }
        }

        return sb.toString();
    }

}
