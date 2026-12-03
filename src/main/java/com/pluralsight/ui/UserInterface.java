package com.pluralsight.ui;

import com.pluralsight.enums.BreadType;
import com.pluralsight.enums.DrinkSize;
import com.pluralsight.enums.SandwichSize;
import com.pluralsight.models.*;
import com.pluralsight.util.ReceiptWriter;

import java.util.*;

public class UserInterface {
    // Properties
    private final Scanner scanner;
    private Order order = new Order();
    private final ReceiptWriter receiptWriter = new ReceiptWriter();

    // Menu data (Toppings)
    private static final String[] MEATS = {"steak", "ham", "salami", "roast beef", "chicken", "bacon"};
    private static final String[] CHEESES = {"american", "provolone", "cheddar", "swiss"};
    private static final String[] REGULAR_TOPPINGS = {"lettuce", "peppers", "onions", "tomatoes", "jalapeños", "cucumbers", "pickles", "guacamole", "mushrooms"};
    private static final String[] SAUCES = {"mayo", "mustard", "ketchup", "italian", "thousand island", "vinaigrette"};
    private static final String[] SIDES = {"au jus", "sauce"};

    // Menu data (Drinks / Chips)
    private static final String[] DRINK_FLAVORS = {"cola", "diet cola", "lemon-lime", "root beer", "iced tea", "lemonade"};
    private static final String[] CHIP_TYPES = {"original", "bbq", "sour cream & onion", "salt & vinegar"};

    // Constructor
    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
    }

    // Helper Methods
    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Error: enter a number from " + min + " to " + max);
            } catch (NumberFormatException e) {
                System.out.println("Error: enter a number from " + min + " to " + max);
            }
        }
    }

    private boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " (Y/N): ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("Y")) {
                return true;
            } else if (input.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println("Error: enter either Y or N");
        }
    }

    private String chooseFromList(String title, String[] options) {
        // Show a numbered list, return the picked option or null if the user picks 0 (done)
        System.out.println("\n" + title);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ".) " + options[i]);
        }
        System.out.println("0.) Done");

        int choice = readInt("-> Enter choice: ", 0, options.length);
        if (choice == 0) {
            return null;
        }
        return options[choice - 1];
    }

    // Methods
    public void homeScreen(){
        boolean running = true;
        while (running) {
            // Prompt user for choice
            System.out.println("\n[HOME SCREEN]");
            System.out.println("Choose one of the following options");
            System.out.println("1.) Order");
            System.out.println("0.) Exit");

            // Route choice to the possible outcomes and error catch
            int choice = readInt("-> Enter choice: ", 0, 1);

            switch (choice) {
                case 1 -> {
                    // Start a fresh order (new order time, empty item list)
                    order = new Order();
                    orderScreen();
                }
                case 0 -> running = false;
            }
        }
    }

    public void orderScreen(){
        boolean running = true;
        while (running) {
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
            int choice = readInt("-> Enter choice: ", 0, 4);

            switch (choice) {
                case 1 -> addSandwich();
                case 2 -> addDrink();
                case 3 -> addChips();
                case 4 -> {
                    // Checkout returns true when the order is finished or canceled
                    if (checkout()) {
                        running = false;
                    }
                }
                case 0 -> {
                    cancelOrder();
                    running = false;
                }
            }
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
            // Get the raw number (inches you picked), ignore anything that isn't a number
            int inches = -1;
            try {
                inches = Integer.parseInt(choice);
            } catch (NumberFormatException e) {
                // Leave inches as -1, no size will match
            }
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
        boolean toasted = readYesNo("Do you want your sandwich toasted?");

        Sandwich sandwich = new Sandwich(size,bread,toasted);

        // Prompt user to add toppings, then add the finished sandwich to the order
        addToppings(sandwich);
        order.addItem(sandwich);
    }

    public void addToppings(Sandwich sandwich) {
        boolean running = true;
        while (running) {
            // Prompt for topping choice selection
            System.out.println("\nSelect a topping to add");
            System.out.println("1.) Premium Toppings (Meat / Cheese)");
            System.out.println("2.) Regular Toppings");
            System.out.println("3.) Sauces");
            System.out.println("4.) Sides");
            System.out.println("0.) Finish");

            // Validate valid choice + input type
            int choice = readInt("-> Enter choice: ", 0, 4);

            // Valid input, move to that screen
            switch (choice) {
                case 1 -> premiumToppingsScreen(sandwich);
                case 2 -> regularToppingsScreen(sandwich);
                case 3 -> saucesScreen(sandwich);
                case 4 -> sidesScreen(sandwich);
                case 0 -> running = false;
            }
        }
    }

    public void premiumToppingsScreen(Sandwich sandwich) {
        boolean running = true;
        while (running) {
            // Prompt user for premium topping type (meat or cheese)
            System.out.println("\n[PREMIUM TOPPINGS]");
            System.out.println("1.) Meat");
            System.out.println("2.) Cheese");
            System.out.println("0.) Back");

            // Get user choice
            int choice = readInt("-> Enter choice: ", 0, 2);

            switch (choice) {
                case 1 -> {
                    // Choose meat to select
                    String name = chooseFromList("Select a meat", MEATS);
                    if (name != null) {
                        // Check if you want extra meat
                        boolean extra = readYesNo("Do you want extra " + name + "?");
                        sandwich.addTopping(new Meat(name, extra));
                    }
                }
                case 2 -> {
                    // Choose cheese to select
                    String name = chooseFromList("Select a cheese", CHEESES);
                    if (name != null) {
                        // Check if you want extra cheese
                        boolean extra = readYesNo("Do you want extra " + name + "?");
                        sandwich.addTopping(new Cheese(name, extra));
                    }
                }
                // Go to previous screen. Break while loop.
                case 0 -> running = false;
            }
        }
    }

    public void regularToppingsScreen(Sandwich sandwich) {
        addFreeToppings(sandwich, "[REGULAR TOPPINGS]", REGULAR_TOPPINGS);
    }

    public void saucesScreen(Sandwich sandwich) {
        addFreeToppings(sandwich, "[SAUCES]", SAUCES);
    }

    public void sidesScreen(Sandwich sandwich) {
        addFreeToppings(sandwich, "[SIDES]", SIDES);
    }

    private void addFreeToppings(Sandwich sandwich, String title, String[] options) {
        // Regular toppings, sauces and sides are all included in the price, so they share one screen
        String name = chooseFromList(title, options);
        while (name != null) {
            sandwich.addTopping(new RegularTopping(name));
            name = chooseFromList(title, options);
        }
    }

    public void addDrink(){
        System.out.println("\n[ADD DRINK]");

        // Choose the drink size
        DrinkSize[] sizes = DrinkSize.values();
        System.out.println("Select a drink size");
        for (int i = 0; i < sizes.length; i++) {
            System.out.println((i + 1) + ".) " + sizes[i]);
        }
        int sizeChoice = readInt("-> Enter choice: ", 1, sizes.length);

        // Choose the flavor, picking 0 cancels adding the drink
        String flavor = chooseFromList("Select a flavor", DRINK_FLAVORS);
        if (flavor == null) {
            System.out.println("Message: Drink not added");
            return;
        }

        order.addItem(new Drink(sizes[sizeChoice - 1], flavor));
    }

    public void addChips(){
        System.out.println("\n[ADD CHIPS]");

        // Choose the chip type, picking 0 cancels adding the chips
        String type = chooseFromList("Select a chip type", CHIP_TYPES);
        if (type == null) {
            System.out.println("Message: Chips not added");
            return;
        }

        order.addItem(new Chips(type));
    }

    public boolean checkout(){
        System.out.println("\n[CHECKOUT]");

        // An order needs at least one item
        if (!order.canCheckout()) {
            System.out.println("Error: add at least one item before checking out");
            return false;
        }

        // Show the receipt and ask to confirm
        System.out.println(order.getReceiptText());
        boolean confirmed = readYesNo("Confirm order?");

        if (confirmed) {
            // Create the receipt file and go back to the home screen
            if (receiptWriter.save(order)) {
                System.out.println("Message: Order confirmed, receipt saved");
            }
        } else {
            // Delete the order and go back to the home screen
            cancelOrder();
        }
        return true;
    }

    public void cancelOrder(){
        // Delete order
        System.out.println("\nMessage: Order canceled");
        order.cancelOrder();
    }

}


