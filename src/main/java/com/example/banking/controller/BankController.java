package com.example.banking.controller;

import com.example.banking.service.BankService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class BankController {

    private final BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    @PostMapping("/deposit")
    public String deposit(@RequestParam int amount) {
        bankService.deposit(amount);
        return "Deposited: " + amount;
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam int amount) {
        bankService.withdraw(amount);
        return "Withdrawn: " + amount;
    }

    @GetMapping("/balance")
    public int balance() {
        return bankService.getBalance();
    }
}