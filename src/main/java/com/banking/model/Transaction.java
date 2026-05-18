package com.banking.model;

import java.time.LocalDateTime;

public class Transaction {

    private String id;

    private TransactionType type;

    private double amount;

    private LocalDateTime date;

    public Transaction(String id, TransactionType type, double amount) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.date = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getDate() {
        return date;
    }
}