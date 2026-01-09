package com.practice.bank.strategy;

public class SavingsInterestCalculator implements InterestCalculator{
    public double calculate(double balance){
        return 0.05;
    }
}
