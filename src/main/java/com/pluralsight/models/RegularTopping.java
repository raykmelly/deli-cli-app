package com.pluralsight.models;

import com.pluralsight.enums.SandwichSize;

import java.math.BigDecimal;

public class RegularTopping extends Topping{
    // Constructor
    public RegularTopping(String name) {
        super(name, false);
    }

    // Methods
    @Override
    public BigDecimal getPrice(SandwichSize size){
        BigDecimal price = BigDecimal.ZERO;

        return price;
    }
}
