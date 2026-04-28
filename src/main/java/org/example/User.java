package org.example;

public class User {
    int id;
    String email;
    String password;
    String pin;
    double balance;

    public User(int id, String email, String password, String pin, double balance) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.pin = pin;
        this.balance = balance;
    }
}
