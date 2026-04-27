package com.bank.controller;

import com.bank.service.BankService;

public class BankController {

    private BankService service = new BankService();

    public void createAccount(String name, int accNo, double balance) {
        service.createAccount(name, accNo, balance);
    }

    public void deposit(int accNo, double amt) {
        service.deposit(accNo, amt);
    }

    public void withdraw(int accNo, double amt) {
        service.withdraw(accNo, amt);
    }

    public void showBalance(int accNo) {
        service.showBalance(accNo);
    }

    public void showHistory(int accNo) {
        service.showHistory(accNo);
    }

    public void applyInterest(int accNo) {
        service.applyInterest(accNo);
    }
}