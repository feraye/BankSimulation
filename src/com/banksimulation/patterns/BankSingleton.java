package com.banksimulation.patterns;

import com.banksimulation.service.Bank;

public class BankSingleton {
    private static BankSingleton instance;
    private final Bank bank;


    private BankSingleton(){
        this.bank=new Bank("MyBank");
    }

    public static BankSingleton getInstance(){
        if (instance==null)
            instance=new BankSingleton();
        return instance;
    }

    public Bank getBank() {
        return bank;
    }
}
