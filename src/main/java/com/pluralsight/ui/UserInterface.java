package com.pluralsight.ui;

import com.pluralsight.enums.BreadType;
import com.pluralsight.enums.SandwichSize;
import com.pluralsight.models.Order;
import com.pluralsight.models.OrderItem;
import com.pluralsight.models.Sandwich;
import com.pluralsight.models.Topping;

import java.util.*;

public class UserInterface {
    // Properties
    private final Scanner scanner;
    private final Order order = new Order();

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
        // Prompt user for choice & display current items ordered
        System.out.println("\n[ORDER SCREEN]");

        // Display everything currently in order or display "None"
        System.out.println("Current items ordered:");

        ArrayList<OrderItem> items = order.getItems();
        if (items.isEmpty()) {
            System.out.println("None");
        } else {
            for (OrderItem item : items) {
                String itemString = item.getDescription() + "\n" +
                        String.format("    $%.2f\n", item.getPrice());
                System.out.println(itemString);
            }
        }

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
        System.out.println("\n[ADD SANDWICH]");

        // Prompt user for the bread type of the sandwich
        System.out.println("What bread do you want? " + Arrays.toString(BreadType.values()));

        // Route choice to the possible outcomes and error catch
        BreadType bread = null;
        while (bread == null) {
            System.out.print("-> Enter choice: ");
            String choice = scanner.nextLine().trim().toUpperCase();   // enum names are uppercase
            try {
                bread = BreadType.valueOf(choice);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: choose one of " + Arrays.toString(BreadType.values()));
            }
        }

        // Prompt user for sandwich size
        System.out.println("What size do you want your sandwich? " + Arrays.toString(SandwichSize.values()));

        // Get the sandwich size
        SandwichSize size = null;
        while (size == null) {
            System.out.print("-> Enter choice: ");
            // Trim the text
            String choice = scanner.nextLine().trim();
            // Replace the quote for inches with nothing
            choice = choice.replace("\"","");
            // Get the raw number (inches you picked)
            int inches = Integer.parseInt(choice);
            // Find the sandwich size constant with the same picked value
            for (SandwichSize sandwichSize : SandwichSize.values()) {
                if (sandwichSize.getInches() == inches) {
                    size = sandwichSize;
                }
            }
            // Catch errors
            if (size == null) {
                System.out.println("Error: pick a correct size: (4\" or 4)");
            }
        }

        // Prompt user if they want sandwich toasted
        System.out.println("Do you want your sandwich toasted? (Y/N)");
        String choice = "None";
        boolean toasted = false;
        while (choice.equalsIgnoreCase("None")) {
            System.out.print("-> Enter choice: ");
            choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("Y")) {
                // Chose yes, change toasted to true
                toasted = true;
            } else if (!choice.equalsIgnoreCase("N")) {
                // Didn't choose no, (yes already verified false), error message
                System.out.println("Error: enter either (Y or N)");
                choice = "None";
            }
        }

        Sandwich sandwich = new Sandwich(size,bread,toasted);
        System.out.println(sandwich.getDescription());

        // Prompt user to add toppings
        //addToppings(sandwich);
    }

    public void addToppings(Sandwich sandwich) {
//        while (true) {
//            // Prompt for topping choice selection
//            System.out.println("Select a topping to add");
//            System.out.println("1.) Premium Toppings (Meat / Cheese)");
//            System.out.println("2.) Regular Toppings");
//            System.out.println("3.) Sauces");
//            System.out.println("4.) Sides");
//            System.out.println("0.) Finish");
//
//            // Validate valid choice + input type
//            boolean running = true;
//            while (running) {
//                try {
//                    int choice = scanner.nextInt();
//                    scanner.nextLine();
//                    if (choice >= 0 && choice <= 4) {
//                        // Valid input, move to that screen
//                        switch (choice) {
//                            case 1 -> premiumToppingsScreen();
//                            case 2 -> regularToppingsScreen();
//                            case 3 -> saucesScreen();
//                            case 4 -> sidesScreen();
//                            case 0 -> running = false;
//                        }
//                    }
//                } catch (InputMismatchException e) {
//                    System.out.println("Error: select a valid number");
//                }
//            }
//
//        }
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
        // Delete order and go back to home screen
        System.out.println("\nMessage: Order canceled");
        order.cancelOrder();
        homeScreen();
    }

}


