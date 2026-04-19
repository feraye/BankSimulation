package com.banksimulation.service;

import com.banksimulation.model.BankAccount;
import com.banksimulation.exception.InsufficientFundsException;
import java.util.ArrayList;
import java.util.List;

public class Bank {
    private final String name;
    private final List<BankAccount> accounts;

    public Bank(String name){
        this.name=name;
        this.accounts=new ArrayList<>();
    }

    public void addAccount(BankAccount account){
        accounts.add(account);
        System.out.println("Account added: "+account.getAccountNumber()+"| Owner: "+account.getOwner());


    }


    public BankAccount findAccount(String accountNumber){
        for(BankAccount account: accounts){
            if(account.getAccountNumber().equals(accountNumber)){
                return  account;
            }
        }
        throw new IllegalArgumentException("Account not found: "+accountNumber);
    }

    public void transfer(String fromAccountNumber,String toAccountNumber,double amount){
        BankAccount from=findAccount(fromAccountNumber);
        BankAccount to=findAccount(toAccountNumber);

        try{
            from.withdraw(amount);
            to.deposit(amount);
            System.out.println("Transfer successful: " + amount
                    + " from " + fromAccountNumber
                    + " to " + toAccountNumber);
        }catch (InsufficientFundsException e){
            System.out.println("Transfer failed: "+e.getMessage());
        }
    }

    public void applyInterestToAll(){
        for(BankAccount account:accounts){
            account.applyInterest();
        }
    }

    public void printAllStatements(){
        System.out.println("=== " + name + " - All Accounts ===");
        for (BankAccount account : accounts) {
            account.printStatement();
            System.out.println();
        }
    }


    public String getName() {
        return name;
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }
}
