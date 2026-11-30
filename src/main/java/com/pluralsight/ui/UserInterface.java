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

    public void orderScreen(){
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
        // TO DO: Make a loop to show everything currently in order or display "None"
        System.out.println("Current items ordered:\nNone");
        System.out.println("Choose one of the following options");
        System.out.println("1.) Add sandwich");
        System.out.println("2.) Add drink");
        System.out.println("3.) Add chips");
        System.out.println("4.) Checkout");
        System.out.println("0.) Cancel order");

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
            case 1 -> addSandwich();
            case 2 -> addDrink();
            case 3 -> addChips();
            case 4 -> checkout();
            case 0 -> cancelOrder();
        }
    }

    public void addSandwich(){
        //
    }

    public void addDrink(){
        //
    }

    public void addChips(){
        //
    }

    public void checkout(){
        //
    }

    public void cancelOrder(){
        //
    }

}


