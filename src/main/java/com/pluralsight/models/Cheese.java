package com.pluralsight.models;

import com.pluralsight.enums.SandwichSize;

import java.math.BigDecimal;

public class Cheese extends Topping {
    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(SandwichSize size){
        BigDecimal price = BigDecimal.ZERO;
        switch (size){
            case FOUR_INCH -> price = new BigDecimal("0.75");
            case EIGHT_INCH -> price = new BigDecimal("1.50");
            case TWELVE_INCH -> price = new BigDecimal("2.25");
        }

        return price;
    }
}
