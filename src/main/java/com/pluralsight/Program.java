package com.pluralsight;

import com.pluralsight.enums.BreadType;
import com.pluralsight.enums.SandwichSize;
import com.pluralsight.models.Meat;
import com.pluralsight.models.Sandwich;
import com.pluralsight.ui.UserInterface;

import java.math.BigDecimal;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        // Create scanner
        Scanner scanner = new Scanner(System.in);

//        BigDecimal testMeatPrice = new Meat("ham",true).getPrice(SandwichSize.FOUR_INCH);
//        System.out.println(testMeatPrice);

//        BigDecimal testSandwichPrice = new Sandwich(SandwichSize.FOUR_INCH, BreadType.WHEAT,false).getPrice();
//        System.out.println(testSandwichPrice);

        // Create userInterface and start program loop
        UserInterface userInterface = new UserInterface(scanner);
        userInterface.homeScreen();

        // Close scanner
        scanner.close();
    }
}