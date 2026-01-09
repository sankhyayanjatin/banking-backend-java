package com.practice.bank.service;

import com.practice.bank.model.*;

public class BankService {

    public void transfer(Account from ,  Account to, double amount){

        if(amount <= 0){
            System.out.println("invalid account ");
        return;
        }

        if (from.getBalance() < amount) {
            System.out.println("Insufficient balance");
            return;
        }


        from.deposit(amount);
        from.withdraw(amount);

        System.out.println("transfer succesfull");

    }


}


//service.transfer(acc1,acc2,2000);