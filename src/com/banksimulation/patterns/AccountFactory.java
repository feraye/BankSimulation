package com.banksimulation.patterns;

import com.banksimulation.model.BankAccount;
import com.banksimulation.model.CheckingAccount;
import com.banksimulation.model.SavingsAccount;

public class AccountFactory {

    public static BankAccount create(String type,String accountNumber,String owner,double initialBalance){
        switch (type.toUpperCase()){
            case "SAVINGS":
                return new SavingsAccount(accountNumber,owner,initialBalance,0.05);
            case "CHECKING":
                return new CheckingAccount(accountNumber,owner,initialBalance,300);
            default:
                throw new IllegalArgumentException("Unknown account type: "+type);
        }
    }
}
