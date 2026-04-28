package org.example;

import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    static int login() {
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        return 0;
    }

    static int register() {
        System.out.println("Username: ");
        String username = scanner.nextLine();
        while (true) {
            System.out.println("Password: ");
            String password = scanner.nextLine();
            System.out.println("Confirm Password: ");
            String passwordConfirmation = scanner.nextLine();

            if (password.equals(passwordConfirmation)) {
                break;
            }
            System.out.println("Passwords do not match");
        }

        return 0;
    }

    static void main() {
        System.out.println("Bank");
        int userId;

        // Account
        while (true) {
            System.out.println("Login/Register");
            System.out.println("[1] Login");
            System.out.println("[2] Register");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice == 1) {
                userId = login();
                break;
            } else if (choice == 2) {
                userId = register();
                break;
            }
            System.out.println("Invalid input");
        }

        System.out.println("Logged in.");
    };
}
