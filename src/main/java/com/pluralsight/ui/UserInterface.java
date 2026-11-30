package com.pluralsight.ui;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UserInterface {
    // Properties
    private final Scanner scanner;

    // Constructor
    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
    }

    // Methods
    public void homeScreen(){
        // Prompt user for choice
        System.out.println("\n[HOME SCREEN]");
        System.out.println("Choose one of the following options");
        System.out.println("1.) Order");
        System.out.println("0.) Exit");

        // Route choice to the possible outcomes and error catch
        int choice;
        while (true) {
            System.out.print("-> Enter choice: ");
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input, enter a number");
                scanner.nextLine();
            }
        }

        switch (choice){
            case 1 -> orderScreen();
            case 0 -> System.exit(0);
        }
}

    public static void orderScreen(){
        // [ORDER SCREEN]
        // Current items ordered:
        // (Display items in Order.java class OR "None")
        // Choose one of the following options
        // 1.) Add sandwich
        // 2.) Add drink
        // 3.) Add chips
        // 4.) Checkout
        // 0.) Cancel order
        // -> Enter choice:

        // Prompt user for choice & display current items ordered
        System.out.println("\n[ORDER SCREEN]");
        System.out.println("Choose one of the following options");
        System.out.println("1.) Add sandwich");
        System.out.println("2.) Add drink");
    }

    public static void addSandwich(){
        //
    }

}


