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

        // Create userInterface and start program loop
        UserInterface userInterface = new UserInterface(scanner);
        userInterface.homeScreen();

        // Close scanner
        scanner.close();
    }
}