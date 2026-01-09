package com.practice.bank.main;

import com.practice.bank.model.*;
import com.practice.bank.service.BankService;


public class Main {

    public static void main(String[] args) {
        Account acc1 = new SavingsAccount("Jatin",20000);
        Account acc2 = new CurrentAccount("keshav",25000);

        BankService service = new BankService();

        service.transfer(acc1,acc2,2000);


       // acc1. deposit(-12);
       // acc2.withdraw((-12));

        System.out.println(acc1.calculateInterest());
        System.out.println(acc2.calculateInterest());

        System.out.println(acc1.getHolderName() + " balance: " + acc1.getBalance());
        System.out.println(acc2.getHolderName() + " balance: " + acc2.getBalance());

       /* System.out.println(acc1.getHolderName() + " Balance: " + acc1.getBalance());
        System.out.println("Interest: " + acc1.calculateInterest());

        System.out.println(acc2.getHolderName() + " Balance: " + acc2.getBalance());
        System.out.println("Interest: " + acc2.calculateInterest());*/





    }


}
