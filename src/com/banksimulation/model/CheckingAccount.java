package com.banksimulation.model;

public class CheckingAccount extends BankAccount{
    private final double overdraftLimit; // how far the balance can go below zero

    public CheckingAccount(String accountNumber, String owner, double initialBalance, double overdraftLimit){
        super(accountNumber,owner,initialBalance);
        this.overdraftLimit=overdraftLimit;
        addToHistory("Checking account created with overdraft limit: "+overdraftLimit);
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return getBalance()-amount>=-overdraftLimit;
    }

    @Override
    public void applyInterest() {
        // Checking accounts pay a 1% monthly fee instead of earning interest.
        // No fee when the balance is zero or negative.
        if (getBalance() <= 0) {
            return;
        }
        double fee=getBalance()*0.01;
        setBalance(getBalance()-fee);
        addToHistory("Monthly fee applied: -"+fee+" | Balance: " + getBalance());
        System.out.println("Monthly fee applied: "+fee);
    }

    public double getOverdraftLimit(){
        return overdraftLimit;
    }
}
