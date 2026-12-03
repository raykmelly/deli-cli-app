package com.pluralsight.models;

import com.pluralsight.enums.SandwichSize;

import java.math.BigDecimal;

public abstract class Topping {
    private String name;
    private boolean extra;

    public Topping(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    @Override
    private BigDecimal getPrice(SandwichSize size){

    }
}
