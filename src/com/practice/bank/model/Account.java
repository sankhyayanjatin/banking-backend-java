package com.practice.bank.model;

import com.practice.bank.strategy.InterestCalculator;

public abstract class Account {

    private String holderName;
    private double balance;
    private InterestCalculator interestCalculator;

    protected Account(String holderName, double balance,
                      InterestCalculator interestCalculator) {
        this.holderName = holderName;
        this.balance = balance;
        this.interestCalculator = interestCalculator;
    }

    public double calculateInterest() {
        return interestCalculator.calculate(balance);
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) balance -= amount;
    }

    public double getBalance() {
        return balance;
    }

    public String getHolderName() {
        return holderName;
    }
}
