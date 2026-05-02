package com.banksimulation.model;

import com.banksimulation.exception.InsufficientFundsException;
import java.util.ArrayList;
import java.util.List;
import com.banksimulation.patterns.AccountObserver;
import java.util.ArrayList;
import java.util.List;

//asbtract because we can not create a back account obj.
public abstract class BankAccount {
    private final String accountNumber;
    private final String owner;
    private double balance; //private because can change with just deposit and withdraw
    private final List<String> transactionHistory;
    private final List<AccountObserver> observers = new ArrayList<>();
    private double lowBalanceThreshold = 100.0;


    public BankAccount(String accountNumber,String owner,double initialBalance){
        this.accountNumber=accountNumber;
        this.owner=owner;
        this.balance=initialBalance;
        this.transactionHistory=new ArrayList<>();
        transactionHistory.add("Account opened with balance: "+initialBalance);
    }

    public void deposit(double amount){
        if(amount<=0){
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance+=amount;
        transactionHistory.add("Deposit: +"+amount+"| Balance: "+ balance);

    }

    public void withdraw(double amount){
        if(amount<=0){
            throw new IllegalArgumentException("Withdrawal amount must be positive.");

        }
        if(!canWithdraw(amount)){
            throw new InsufficientFundsException(amount);
        }
        balance-=amount;
        transactionHistory.add("Withdrawal: -"+amount+"| Balance: "+balance );
        notifyObservers();
    }

    protected abstract boolean canWithdraw(double amount);//accourding to the account's limit

    public abstract void applyInterest();

    public void printStatement(){
        System.out.println(("---Account Statement---"));
        System.out.println(("Account: "+accountNumber));
        System.out.println(("Owner: "+owner));
        System.out.println(("Balance: "+balance));
        System.out.println(("Transaction history:"));
        for(String record: transactionHistory){
            System.out.println(" "+record);
        }
    }

    public void addObserver(AccountObserver observer){
        observers.add(observer);
    }

    private void notifyObservers(){
        if(balance < lowBalanceThreshold){
            for(AccountObserver observer: observers){
                observer.onLowBalance(accountNumber,balance);
            }
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }
    protected void addToHistory(String record){
        transactionHistory.add(record);
    }

}
