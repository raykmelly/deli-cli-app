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
        switch (size){
            case FOUR_INCH -> price = new BigDecimal("1.00");
            case EIGHT_INCH -> price = new BigDecimal("2.00");
            case TWELVE_INCH -> price = new BigDecimal("3.00");
        }

        return price;
    }
}
