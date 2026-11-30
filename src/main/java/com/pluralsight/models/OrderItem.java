package com.pluralsight.models;

import java.math.BigDecimal;

public interface OrderItem {
    // Forces ordered items to have a getDescription(); method
    String getDescription();
    // Forces ordered items to have a getPrice(); method
    BigDecimal getPrice();
}
