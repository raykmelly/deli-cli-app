package com.pluralsight;

import com.pluralsight.enums.SandwichSize;
import com.pluralsight.models.Meat;
import com.pluralsight.ui.UserInterface;

import java.math.BigDecimal;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        // Create scanner
        Scanner scanner = new Scanner(System.in);

        BigDecimal testMeatPrice = new Meat("ham",false).getPrice(SandwichSize.FOUR_INCH);
        System.out.println(testMeatPrice);

        // Create userInterface and start program loop
        UserInterface userInterface = new UserInterface(scanner);
        userInterface.homeScreen();

        // Close scanner
        scanner.close();
    }
}