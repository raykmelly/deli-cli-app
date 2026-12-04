package com.pluralsight.ui;

import com.pluralsight.enums.BreadType;
import com.pluralsight.enums.DrinkSize;
import com.pluralsight.enums.SandwichSize;
import com.pluralsight.models.Cheese;
import com.pluralsight.models.Chips;
import com.pluralsight.models.Drink;
import com.pluralsight.models.Meat;
import com.pluralsight.models.Order;
import com.pluralsight.models.RegularTopping;
import com.pluralsight.models.Sandwich;
import com.pluralsight.util.ReceiptWriter;

import java.util.Scanner;

public class UserInterface {
    // Properties
    private final Scanner scanner;
    private Order order = new Order();
    private final ReceiptWriter receiptWriter = new ReceiptWriter();

    // Menu data
    private static final String[] MEATS = {"steak", "ham", "salami", "roast beef", "chicken", "bacon"};
    private static final String[] CHEESES = {"american", "provolone", "cheddar", "swiss"};
    private static final String[] REGULAR_TOPPINGS = {"lettuce", "peppers", "onions", "tomatoes", "jalapeños", "cucumbers", "pickles", "guacamole", "mushrooms"};
    private static final String[] SAUCES = {"mayo", "mustard", "ketchup", "italian", "thousand island", "vinaigrette"};
    private static final String[] SIDES = {"au jus", "sauce"};
    private static final String[] DRINK_FLAVORS = {"cola", "diet cola", "lemon-lime", "root beer", "iced tea", "lemonade"};
    private static final String[] CHIP_TYPES = {"original", "bbq", "sour cream & onion", "salt & vinegar"};

    private static final String CHOICE_PROMPT = "Enter choice:";

    // Constructor
    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
    }

    // Helper Methods
    private int readInt(String prompt, int min, int max) {
        while (true) {
            Display.prompt(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                Display.error("Enter a number from " + min + " to " + max);
            } catch (NumberFormatException e) {
                Display.error("Enter a number from " + min + " to " + max);
            }
        }
    }

    private boolean readYesNo(String prompt) {
        while (true) {
            Display.prompt(prompt + " (Y/N):");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("Y")) {
                return true;
            } else if (input.equalsIgnoreCase("N")) {
                return false;
            }
            Display.error("Enter either Y or N");
        }
    }

    private int chooseIndex(String title, String[] options, String zeroLabel) {
        // Show a numbered menu, return the picked number (1 to options.length) or 0 for the back option
        String[] menuOptions = new String[options.length + 1];
        for (int i = 0; i < options.length; i++) {
            menuOptions[i] = (i + 1) + "|" + options[i];
        }
        menuOptions[options.length] = "0|" + zeroLabel;

        Display.menu(title, menuOptions);
        return readInt(CHOICE_PROMPT, 0, options.length);
    }

    private String chooseFromList(String title, String[] options, String zeroLabel) {
        // Return the picked option, or null if the user picks the back option
        int choice = chooseIndex(title, options, zeroLabel);
        if (choice == 0) {
            return null;
        }
        return options[choice - 1];
    }

    /*
    [NEW COOL STUFF!]
    ----------------------------------------------------------------------------------------------------------
    <T> makes the method generic, so one method can work for any enum without being copied for each one.
    T is a placeholder for "whatever type gets passed in."

    T is only a convention, short for "Type." You could write <E> or <Item> and it would behave the same.
    You'll also see it in ArrayList<Topping>, where ArrayList is declared generically, and you supply the type.

    <T> is what lets one method work for any enum type and return that same type,
    and an ArrayList wouldn't replace it because the method would still need to accept
     and return "whatever type is in the list," which is exactly what T stands for.

     (Fun fact, it doesn't accept double or int. No primitives. Objects only baby)
     */

    private <T> T chooseFromValues(String title, T[] values, String zeroLabel) {
        // Same as chooseFromList, but for enums. Shows each value's toString(), returns the enum value
        String[] labels = new String[values.length];
        for (int i = 0; i < values.length; i++) {
            labels[i] = String.valueOf(values[i]);
        }
        int choice = chooseIndex(title, labels, zeroLabel);
        if (choice == 0) {
            return null;
        }
        return values[choice - 1];
    }

    // Methods
    public void homeScreen(){
        boolean running = true;
        while (running) {
            // Prompt user for choice
            Display.menu("Home", "1|New order", "0|Exit");

            // Route choice to the possible outcomes
            int choice = readInt(CHOICE_PROMPT, 0, 1);

            switch (choice) {
                case 1 -> {
                    // Start a fresh order (new order time, empty item list)
                    order = new Order();
                    orderScreen();
                }
                case 0 -> running = false;
            }
        }
        Display.hint("\nThanks for stopping by!");
    }

    public void orderScreen(){
        boolean running = true;
        while (running) {
            // Display everything currently in the order, then prompt user for choice
            Display.order("Current order", order.getItems());
            Display.menu("Order",
                    "1|Add sandwich",
                    "2|Add drink",
                    "3|Add chips",
                    "4|Checkout",
                    "0|Cancel order");

            // Route choice to the possible outcomes
            int choice = readInt(CHOICE_PROMPT, 0, 4);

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
        // Choose the bread, picking 0 cancels the sandwich
        BreadType bread = chooseFromValues("Select your bread", BreadType.values(), "Cancel sandwich");
        if (bread == null) {
            Display.hint("Sandwich canceled");
            return;
        }

        // Choose the size, picking 0 cancels the sandwich
        SandwichSize size = chooseFromValues("Select your size", SandwichSize.values(), "Cancel sandwich");
        if (size == null) {
            Display.hint("Sandwich canceled");
            return;
        }

        // Prompt user if they want sandwich toasted
        boolean toasted = readYesNo("Would you like it toasted?");

        Sandwich sandwich = new Sandwich(size, bread, toasted);

        // Prompt user to add toppings, then add the finished sandwich to the order
        addToppings(sandwich);
        order.addItem(sandwich);
        Display.success("Sandwich added to your order");
    }

    public void addToppings(Sandwich sandwich) {
        boolean running = true;
        while (running) {
            // Show the sandwich so far, then prompt for topping choice selection
            Display.sandwich(sandwich.getDescription(), sandwich.getPrice());
            Display.menu("Toppings",
                    "1|Premium (meat / cheese)",
                    "2|Regular toppings",
                    "3|Sauces",
                    "4|Sides",
                    "0|Finish sandwich");

            int choice = readInt(CHOICE_PROMPT, 0, 4);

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
            Display.menu("Premium toppings", "1|Meat", "2|Cheese", "0|Back");

            int choice = readInt(CHOICE_PROMPT, 0, 2);

            switch (choice) {
                case 1 -> {
                    // Choose the meat, then check if you want extra
                    String name = chooseFromList("Select a meat", MEATS, "Back");
                    if (name != null) {
                        boolean extra = readYesNo("Do you want extra " + name + "?");
                        sandwich.addTopping(new Meat(name, extra));
                        Display.success("Added " + (extra ? "extra " : "") + name);
                    }
                }
                case 2 -> {
                    // Choose the cheese, then check if you want extra
                    String name = chooseFromList("Select a cheese", CHEESES, "Back");
                    if (name != null) {
                        boolean extra = readYesNo("Do you want extra " + name + "?");
                        sandwich.addTopping(new Cheese(name, extra));
                        Display.success("Added " + (extra ? "extra " : "") + name);
                    }
                }
                // Go to previous screen. Break while loop.
                case 0 -> running = false;
            }
        }
    }

    public void regularToppingsScreen(Sandwich sandwich) {
        addFreeToppings(sandwich, "Regular toppings", REGULAR_TOPPINGS);
    }

    public void saucesScreen(Sandwich sandwich) {
        addFreeToppings(sandwich, "Sauces", SAUCES);
    }

    public void sidesScreen(Sandwich sandwich) {
        addFreeToppings(sandwich, "Sides", SIDES);
    }

    private void addFreeToppings(Sandwich sandwich, String title, String[] options) {
        // Regular toppings, sauces and sides are all included in the price, so they share one screen
        String name = chooseFromList(title, options, "Done");
        while (name != null) {
            sandwich.addTopping(new RegularTopping(name));
            Display.success("Added " + name + " (included)");
            name = chooseFromList(title, options, "Done");
        }
    }

    public void addDrink(){
        // Choose the drink size, picking 0 cancels the drink
        DrinkSize size = chooseFromValues("Select a drink size", DrinkSize.values(), "Cancel");
        if (size == null) {
            Display.hint("Drink not added");
            return;
        }

        // Choose the flavor, picking 0 cancels the drink
        String flavor = chooseFromList("Select a flavor", DRINK_FLAVORS, "Cancel");
        if (flavor == null) {
            Display.hint("Drink not added");
            return;
        }

        Drink drink = new Drink(size, flavor);
        order.addItem(drink);
        Display.success("Added " + drink.getDescription());
    }

    public void addChips(){
        // Choose the chip type, picking 0 cancels the chips
        String type = chooseFromList("Select a chip type", CHIP_TYPES, "Cancel");
        if (type == null) {
            Display.hint("Chips not added");
            return;
        }

        Chips chips = new Chips(type);
        order.addItem(chips);
        Display.success("Added " + chips.getDescription());
    }

    public boolean checkout(){
        // An order needs at least one item
        if (!order.canCheckout()) {
            Display.error("Add at least one item before checking out");
            return false;
        }

        // Show the order and ask to confirm
        Display.order("Checkout", order.getItems());
        System.out.println();
        boolean confirmed = readYesNo("Confirm order?");

        if (confirmed) {
            // Create the receipt file and go back to the home screen
            if (receiptWriter.save(order)) {
                Display.success("Order confirmed, receipt saved");
            }
        } else {
            // Delete the order and go back to the home screen
            cancelOrder();
        }
        return true;
    }

    public void cancelOrder(){
        // Delete order
        order.cancelOrder();
        Display.hint("Order canceled");
    }

}