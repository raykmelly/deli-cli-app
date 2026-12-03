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
        // Regular charge for cheese on sandwich
        switch (size){
            case FOUR_INCH -> price = new BigDecimal("0.75");
            case EIGHT_INCH -> price = new BigDecimal("1.50");
            case TWELVE_INCH -> price = new BigDecimal("2.25");
        }
        // Extra charge for cheese on sandwich
        if (isExtra()) {
            BigDecimal extraCharge = BigDecimal.ZERO;
            switch (size){
                case FOUR_INCH -> extraCharge = new BigDecimal("0.30");
                case EIGHT_INCH -> extraCharge = new BigDecimal("0.60");
                case TWELVE_INCH -> extraCharge = new BigDecimal("0.90");
            }
            price = price.add(extraCharge);
        }

        return price;
    }
}
