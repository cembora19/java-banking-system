package com.banking.service;

import com.banking.repository.AccountJdbcRepository;

public class AccountService {

    private AccountJdbcRepository accountRepo = new AccountJdbcRepository();

    public String createAccount(double balance, String userId) {

        if (balance < 0) {
            throw new IllegalArgumentException("Balance negatif olamaz");
        }

        return accountRepo.addAccount(balance, userId);
    }
}