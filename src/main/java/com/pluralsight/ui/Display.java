package com.pluralsight.ui;

import com.pluralsight.models.OrderItem;

import java.io.PrintStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

public class Display {
    // Palette: cheddar orange accent, mustard yellow for prices, lettuce green and tomato red for status
    public static final String RESET   = "\u001B[0m";
    public static final String BOLD    = "\u001B[1m";
    public static final String DIM     = "\u001B[90m";
    public static final String ACCENT  = "\u001B[38;5;208m";
    public static final String MUSTARD = "\u001B[38;5;220m";
    public static final String GREEN   = "\u001B[38;5;71m";
    public static final String RED     = "\u001B[38;5;167m";

    private static final String APP_NAME = "DELI-cious";
    private static final int WIDTH = 44;          // inner width of menu boxes

    private Display() {}

    // Call once at the start of main so box characters display correctly on Windows
    public static void init() {
        // Makes sure the characters being printed are in UTF_8 and not the default
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
    }

    // Launch screen: spaced-out deli name between two orange rules, then waits for Enter
    public static void splash(Scanner scanner) {
        String rule = ACCENT + "─".repeat(WIDTH + 2) + RESET;
        System.out.println();
        System.out.println(rule);
        System.out.println();
        System.out.println(BOLD + ACCENT + centered(spaced(APP_NAME.toUpperCase())) + RESET);
        System.out.println(DIM + centered("Fresh sandwiches  ·  Made to order") + RESET);
        System.out.println();
        System.out.println(rule);
        System.out.println();
        System.out.println(DIM + centered("Press Enter to start") + RESET);
        scanner.nextLine();
    }

    // Menu box. Each option is written as "KEY|Label", for example "1|Add sandwich"
    public static void menu(String title, String... options) {
        String bar = "─".repeat(WIDTH);
        System.out.println();
        System.out.println(DIM + "┌" + bar + "┐" + RESET);

        String plainTitle = " " + APP_NAME + "  ·  " + title;
        System.out.println(row(" " + BOLD + ACCENT + APP_NAME + RESET + DIM + "  ·  " + RESET + BOLD + title + RESET,
                plainTitle.length()));

        System.out.println(DIM + "├" + bar + "┤" + RESET);
        for (String option : options) {
            String[] parts = option.split("\\|", 2);
            String colored = "  " + DIM + "[" + ACCENT + parts[0] + DIM + "]" + RESET + "  " + parts[1];
            int plainLength = 2 + 1 + parts[0].length() + 1 + 2 + parts[1].length();
            System.out.println(row(colored, plainLength));
        }
        System.out.println(DIM + "└" + bar + "┘" + RESET);
    }

    // Section title for screens that are not menus, such as the order list
    public static void section(String title) {
        System.out.println();
        System.out.println(BOLD + title + RESET);
        System.out.println(DIM + "─".repeat(WIDTH + 2) + RESET);
    }

    // Numbered list of everything in the order, with a price column and a total
    public static void order(String title, List<OrderItem> items) {
        section(title);

        if (items.isEmpty()) {
            hint("Nothing ordered yet.");
            return;
        }

        BigDecimal total = BigDecimal.ZERO;
        int number = 1;
        for (OrderItem item : items) {
            printItem(" " + number + "  ", item.getDescription(), item.getPrice());
            total = total.add(item.getPrice());
            number++;
        }

        System.out.println(DIM + "─".repeat(WIDTH + 2) + RESET);
        System.out.println(priceLine(BOLD + "    Total" + RESET, 9, total, true));
    }

    // Live view of the sandwich while toppings are being added
    public static void sandwich(String description, BigDecimal price) {
        section("Your sandwich");
        printItem(" ", description, price);
    }

    public static void prompt(String text) {
        System.out.print(ACCENT + "› " + RESET + text + " ");
    }

    // Dim helper text, such as tips
    public static void hint(String text) {
        System.out.println(DIM + text + RESET);
    }

    public static void success(String message) {
        System.out.println(GREEN + "✔ " + message + RESET);
    }

    public static void error(String message) {
        System.out.println(RED + "✖ " + message + RESET);
    }

    // Prints one item: first description line with the price on the right, toppings underneath
    private static void printItem(String prefix, String description, BigDecimal price) {
        String[] lines = description.split("\n");
        String plainLeft = prefix + lines[0];
        System.out.println(priceLine(plainLeft, plainLeft.length(), price, false));

        for (int i = 1; i < lines.length; i++) {
            String topping = lines[i].trim().replaceFirst("^- ", "");
            System.out.println(DIM + " ".repeat(prefix.length() + 2) + "· " + topping + RESET);
        }
    }

    // Left text, padding, then the price in mustard yellow at the right edge
    private static String priceLine(String left, int plainLength, BigDecimal price, boolean bold) {
        String priceText = String.format("$%.2f", price);
        int gap = Math.max(1, WIDTH + 2 - plainLength - priceText.length());
        return left + " ".repeat(gap) + (bold ? BOLD : "") + MUSTARD + priceText + RESET;
    }

    // One box row: colored content, padded using its plain (uncolored) length
    private static String row(String colored, int plainLength) {
        return DIM + "│" + RESET + colored + " ".repeat(Math.max(0, WIDTH - plainLength)) + DIM + "│" + RESET;
    }

    // "DELI-CIOUS" becomes "D E L I - C I O U S" (one space between letters, three between words)
    private static String spaced(String text) {
        StringBuilder out = new StringBuilder();
        for (char c : text.toCharArray()) {
            out.append(c == ' ' ? "  " : c + " ");
        }
        return out.toString().stripTrailing();
    }

    // Pads the left side so the text sits in the middle of the menu width
    private static String centered(String text) {
        return " ".repeat(Math.max(0, (WIDTH + 2 - text.length()) / 2)) + text;
    }
}