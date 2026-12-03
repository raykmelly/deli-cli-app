package com.pluralsight;

import com.pluralsight.ui.Display;
import com.pluralsight.ui.UserInterface;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        // Make sure box characters print correctly, then create scanner
        Display.init();
        Scanner scanner = new Scanner(System.in);

        // Launch screen, waits for the user to press Enter
        Display.splash(scanner);

        // Create userInterface and start program loop
        UserInterface userInterface = new UserInterface(scanner);
        userInterface.homeScreen();

        // Close scanner
        scanner.close();
    }
}
