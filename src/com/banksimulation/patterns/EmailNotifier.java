package com.banksimulation.patterns;

public class EmailNotifier implements AccountObserver{
    private final String email;

    public EmailNotifier(String email){
        this.email=email;
    }

    @Override
    public void onLowBalance(String accountNumber, double balance) {
        System.out.println("EMAIL SENT to "+email+": Low balance on account "+accountNumber+" | Balance: "+balance);
    }
}
