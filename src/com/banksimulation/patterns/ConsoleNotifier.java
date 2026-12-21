package com.banksimulation.patterns;

public class ConsoleNotifier implements AccountObserver{

    @Override
    public void onLowBalance(String accountNumber, double balance) {
        System.out.println("WARNING: Low balance on account "+accountNumber+" | Balance: " + balance);
    }
}
