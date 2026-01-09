package com.practice.bank.model;

import com.practice.bank.strategy.SavingsInterestCalculator;

public class SavingsAccount extends Account {

    public SavingsAccount(String holderName ,double balance){
        super(holderName,balance,new SavingsInterestCalculator());

    }




}
