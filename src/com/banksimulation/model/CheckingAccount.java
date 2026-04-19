package com.banksimulation.model;

public class CheckingAccount extends BankAccount{
    private final double overdraftLimit;//eksi bakiye limiti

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
        double fee=getBalance()*0.01;
        setBalance(getBalance()-fee);
        addToHistory("Monthly fee applied: -"+fee+"| Balance: "+getBalance());
        System.out.println("Monthly fee applied: "+fee);
    }

    public double getOverdraftLimit(){
        return overdraftLimit;
    }
}
