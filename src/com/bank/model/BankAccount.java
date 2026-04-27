package com.bank.model;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private String name;
    private int accNo;
    private double balance;
    private List<Transaction> history = new ArrayList<>();
    private double dailyWithdraw = 0;

    public BankAccount(String name, int accNo, double balance) {
        this.name = name;
        this.accNo = accNo;
        this.balance = balance;
    }

    public String getName() { return name; }
    public int getAccNo() { return accNo; }
    public double getBalance() { return balance; }
    public List<Transaction> getHistory() { return history; }
    public double getDailyWithdraw() { return dailyWithdraw; }

    public void setBalance(double balance) { this.balance = balance; }
    public void setDailyWithdraw(double amt) { this.dailyWithdraw = amt; }
}