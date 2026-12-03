package com.pluralsight.util;

import com.pluralsight.models.Order;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    // Properties
    private static final String FOLDER = "src/main/resources/receipts";

    // Methods
    public boolean save(Order order) {
        // Make the receipts folder if it doesn't exist yet
        File folder = new File(FOLDER);
        folder.mkdirs();

        // File name comes from the order time, example: 20261203-125530.txt
        String fileName = order.getOrderTime().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";
        File file = new File(folder, fileName);

        try (FileWriter writer = new FileWriter(file)) {
            writer.write(order.getReceiptText());
            return true;
        } catch (IOException e) {
            System.out.println("Error: could not save receipt (" + e.getMessage() + ")");
            return false;
        }
    }
}
