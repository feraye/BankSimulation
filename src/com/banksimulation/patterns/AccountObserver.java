package com.banksimulation.patterns;

public interface AccountObserver {
    void onLowBalance(String accountNumber, double balance);
}
