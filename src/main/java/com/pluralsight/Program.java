package com.pluralsight;

import com.pluralsight.ui.UserInterface;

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