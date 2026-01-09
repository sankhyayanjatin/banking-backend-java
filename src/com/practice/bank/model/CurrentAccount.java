package com.practice.bank.model;

import com.practice.bank.strategy.CurrentInterestCalculator;

public class CurrentAccount extends Account{

    public CurrentAccount(String holderName, double balance) {
        super(holderName, balance, new CurrentInterestCalculator());
    }


}
