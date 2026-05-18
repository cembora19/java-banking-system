package com.banking.model;

public class Account {

    private double balance;

    public Account(double initialBalance) {

        if (initialBalance < 0) {
            System.out.println("Baslangic bakiyesi negatif olamaz");
            balance = 0;
        } else {
            this.balance = initialBalance;
        }
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }

    public void transfer(Account targetAccount, double amount) {

        this.withdraw(amount);
        targetAccount.deposit(amount);

        System.out.println("Transfer yapildi");
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}