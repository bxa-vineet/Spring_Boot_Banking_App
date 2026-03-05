package com.example.banking.service;

import com.example.banking.annotation.TrackExecution;
import org.springframework.stereotype.Service;

@Service
public class BankService {

    private int balance = 0;

    @TrackExecution
    public void deposit(int amount) {
        balance += amount;
    }

    @TrackExecution
    public void withdraw(int amount) {
        if (amount > balance) {
            throw new RuntimeException("Insufficient balance");
        }
        balance -= amount;
    }

    public int getBalance() {
        return balance;
    }
}