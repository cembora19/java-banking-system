package com.banking.repository;

import java.util.HashMap;

import com.banking.model.Transaction;

public class TransactionRepository {

    private HashMap<String, Transaction> transactions = new HashMap<>();

    public void save(String id, Transaction transaction) {
        transactions.put(id, transaction);
    }

    public Transaction findById(String id) {
        return transactions.get(id);
    }

    public HashMap<String, Transaction> findAll() {
        return transactions;
    }
}