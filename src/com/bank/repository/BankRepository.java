package com.bank.repository;

import com.bank.model.BankAccount;
import java.util.ArrayList;
import java.util.List;

public class BankRepository {

    private List<BankAccount> accounts = new ArrayList<>();

    public List<BankAccount> save(BankAccount acc) {
        accounts.add(acc);
        return accounts;
    }

    public BankAccount findByAccNo(int accNo) {
        for (BankAccount acc : accounts) {
            if (acc.getAccNo() == accNo) {
                return acc;
            }
        }
        return null;
    }
}