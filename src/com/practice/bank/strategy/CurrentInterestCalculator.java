package com.practice.bank.strategy;

public class CurrentInterestCalculator implements InterestCalculator{
@Override
    public double calculate(double balance) {
        return balance * 0.02;
    }


}
