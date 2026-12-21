package com.banksimulation.model;

public class SavingsAccount extends BankAccount{
    private final double interestRate; // e.g. 0.05 = 5%

    public SavingsAccount(String accountNumber,String owner,double initialBalance, double interestRate){
        super(accountNumber, owner, initialBalance); // the parent sets the common fields
        this.interestRate=interestRate;
        addToHistory("Savings account created with interest rate: " + interestRate * 100 + "%");
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return getBalance()>=amount;
    }

    @Override
    public void applyInterest() {
        double interest=getBalance()*interestRate;
        setBalance(getBalance()+interest);
        addToHistory("Interest applied: "+interest+" | Balance: " + getBalance());
        System.out.println("Interest applied: "+interest);
    }

    public double getInterestRate() {
        return interestRate;
    }
}
