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
        // Regular prices for sandwich
        switch (size){
            case FOUR_INCH -> price = new BigDecimal("1.00");
            case EIGHT_INCH -> price = new BigDecimal("2.00");
            case TWELVE_INCH -> price = new BigDecimal("3.00");
        }
        // Extra charge for meat on sandwich
        if (isExtra()) {
            BigDecimal extraCharge = BigDecimal.ZERO;
            switch (size){
                case FOUR_INCH -> extraCharge = new BigDecimal("0.50");
                case EIGHT_INCH -> extraCharge = new BigDecimal("1.00");
                case TWELVE_INCH -> extraCharge = new BigDecimal("1.50");
            }
            price = price.add(extraCharge);
        }

        return price;
    }
}
