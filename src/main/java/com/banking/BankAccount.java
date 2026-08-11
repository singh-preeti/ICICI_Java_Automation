package com.banking;

public class BankAccount {

    private double balance;

    // Constructor
    public BankAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException(
                "Initial balance cannot be negative"
            );
        }

        this.balance = initialBalance;
    }

    // Deposit money
    public void deposit(double amount) {

        try {
            if (amount <= 0) {
                throw new IllegalArgumentException(
                    "Deposit amount must be greater than 0"
                );
            }

            balance += amount;

            System.out.println("Deposited: " + amount);

        } catch (RuntimeException e) {
            System.out.println("Deposit Error: " + e.getMessage());
        }
    }

    // Withdraw money
    public void withdraw(double amount) {

        try {
            if (amount <= 0) {
                throw new IllegalArgumentException(
                    "Withdrawal amount must be greater than 0"
                );
            }

            if (amount > balance) {
                throw new IllegalArgumentException(
                    "Insufficient balance"
                );
            }

            balance -= amount;

            System.out.println("Withdrawn: " + amount);

        } catch (RuntimeException e) {
            System.out.println("Withdrawal Error: " + e.getMessage());
        }
    }

    // Show balance
    public double showBalance() {

        System.out.println("Current Balance: " + balance);

        return balance;
    }
}