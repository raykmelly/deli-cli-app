package com.pluralsight.models;

import com.pluralsight.enums.SandwichSize;

import java.math.BigDecimal;

public class Meat extends Topping{
    public Meat(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(SandwichSize size){
        BigDecimal price = BigDecimal.ZERO;

        return price;
    }
}
