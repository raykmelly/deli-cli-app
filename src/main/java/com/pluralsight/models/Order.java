package com.pluralsight.models;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Order{
    // Properties
    private final LocalDateTime orderTime;
    private final ArrayList<OrderItem> items;

    // Menu data
    private static final String[] MEATS = {"steak", "ham", "salami", "roast beef", "chicken", "bacon"};
    private static final String[] CHEESES = {"american", "provolone", "cheddar", "swiss"};
    private static final String[] REGULAR_TOPPINGS = {"lettuce", "peppers", "onions", "tomatoes", "jalapeños", "cucumbers", "pickles", "guacamole", "mushrooms"};
    private static final String[] SAUCES = {"mayo", "mustard", "ketchup", "italian", "thousand island", "vinaigrette"};
    private static final String[] SIDES = {"au jus", "sauce"};

    // Constructor
    public Order() {
        this.orderTime = LocalDateTime.now();
        this.items = new ArrayList<OrderItem>();
    }

    // Methods
    public void addItem(OrderItem item){
        // Add an item into the items arraylist
        items.add(item);
    }

    public void cancelOrder(){
        // Clear all items in the order
        items.clear();
    }

    public BigDecimal getTotal() {
        // Loop through all items in order and add the price together
        BigDecimal total = new BigDecimal("0");
        for (OrderItem item : items) {
            total = total.add(item.getPrice());
        }
        return total;
    }

    public boolean canCheckout() {
        // Make sure there are items in the arraylist
        return !items.isEmpty();
    }

    public String getReceiptText(){
        StringBuilder sb = new StringBuilder();
        sb.append("DELI-cious Receipt\n");
        sb.append(orderTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))).append("\n\n");

        for (OrderItem item : items) {
            sb.append(item.getDescription()).append("\n");
            sb.append(String.format("    $%.2f\n", item.getPrice()));
        }

        sb.append("\n").append(String.format("TOTAL: $%.2f\n", getTotal()));
        return sb.toString();
    }

    // Getters
    public LocalDateTime getOrderTime() {
        // Get the order time for ReceiptWriter.java
        return orderTime;
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }
}
