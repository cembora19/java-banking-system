package com.banking.service;

import java.util.UUID;

import com.banking.model.Transaction;
import com.banking.model.TransactionType;
import com.banking.repository.TransactionRepository;

public class TransactionService {

    private TransactionRepository transactionRepository = new TransactionRepository();

    public void addTransaction(TransactionType type, double amount) {

        String id = UUID.randomUUID().toString();

        Transaction transaction = new Transaction(id, type, amount);

        transactionRepository.save(id, transaction);
    }

    public void showAllTransactions() {

        System.out.println("=== ALL TRANSACTIONS ===");

        for (Transaction t : transactionRepository.findAll().values()) {

            System.out.println(
                    t.getId() + " | " +
                            t.getType() + " | " +
                            t.getAmount() + " | " +
                            t.getDate());
        }
    }

    public void getTransactionsByType(TransactionType type) {

        System.out.println("=== FILTERED ===");

        for (Transaction t : transactionRepository.findAll().values()) {

            if (t.getType() == type) {

                System.out.println(
                        t.getId() + " | " +
                                t.getType() + " | " +
                                t.getAmount());
            }
        }
    }

    public Transaction getTransactionById(String id) {
        return transactionRepository.findById(id);
    }
}