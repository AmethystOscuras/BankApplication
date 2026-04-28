package org.example;

import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Scanner;
import java.security.MessageDigest;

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
        System.out.print("Email: ");
        String email = scanner.nextLine();
        String password;
        while (true) {
            System.out.print("Password: ");
            password = scanner.nextLine();
            System.out.print("Confirm Password: ");
            String passwordConfirmation = scanner.nextLine();

            if (password.equals(passwordConfirmation)) {
                break;
            }
            System.out.println("Passwords do not match");
        }

        byte[] bytes = password.getBytes(StandardCharsets.UTF_8);
        MessageDigest md;
        try {
            md = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        byte[] digest = md.digest(bytes);
        String hashed = Base64.getEncoder().encodeToString(digest);

        // Insert
        int pin = (int)(Math.random() * 9000) + 1000;
        Database db = new Database();
        return db.createUser(email, hashed, String.valueOf(pin));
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

        System.out.println("Logged in with id " + userId);
    };
}
