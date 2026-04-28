package org.example;

public class Transaction {
    int id;
    int userId;
    String type;
    double amount;
    String createdAt;

    public Transaction(int id, int userId, String type, double amount, String createdAt) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.amount = amount;
        this.createdAt = createdAt;
    }
}
