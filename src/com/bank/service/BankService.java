package com.bank.service;

import com.bank.exception.InsufficientBalanceException;
import com.bank.model.*;
import com.bank.repository.BankRepository;

public class BankService {

    private BankRepository repo = new BankRepository();

    private final double MIN_BAL = 1000;
    private final double DAILY_LIMIT = 25000;
    private final double RATE = 0.04;

    public void createAccount(String name, int accNo, double balance) {
        if (balance < MIN_BAL) {
            throw new IllegalArgumentException("Minimum ₹1000 required");
        }

        BankAccount acc = new BankAccount(name, accNo, balance);
        repo.save(acc);
    }

    public void deposit(int accNo, double amt) {
        BankAccount acc = repo.findByAccNo(accNo);
        acc.setBalance(acc.getBalance() + amt);
        acc.getHistory().add(new Transaction("Deposit", amt));
    }

    public void withdraw(int accNo, double amt) {
        BankAccount acc = repo.findByAccNo(accNo);

        if (amt > DAILY_LIMIT - acc.getDailyWithdraw()) {
            throw new IllegalArgumentException("Daily limit exceeded");
        }

        if (acc.getBalance() - amt < MIN_BAL) {
            throw new InsufficientBalanceException("Minimum balance ₹1000 required");
        }

        acc.setBalance(acc.getBalance() - amt);
        acc.setDailyWithdraw(acc.getDailyWithdraw() + amt);
        acc.getHistory().add(new Transaction("Withdraw", amt));
    }

    public void applyInterest(int accNo) {
        BankAccount acc = repo.findByAccNo(accNo);

        double interest = (acc.getBalance() * RATE) / 12;
        acc.setBalance(acc.getBalance() + interest);

        acc.getHistory().add(new Transaction("Interest", interest));
    }

    public void showBalance(int accNo) {
        BankAccount acc = repo.findByAccNo(accNo);
        System.out.println("💰 Balance: ₹" + acc.getBalance());
    }

    public void showHistory(int accNo) {
        BankAccount acc = repo.findByAccNo(accNo);

        System.out.println("\n📜 Transactions:");
        for (Transaction t : acc.getHistory()) {
            System.out.println(t);
        }
    }
}