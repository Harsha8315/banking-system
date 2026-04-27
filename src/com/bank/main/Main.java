package com.bank.main;

import java.util.Scanner;
import com.bank.controller.BankController;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankController controller = new BankController();

        int accNo = 0;

        while (true) {
            System.out.println("\n====== BANK MENU ======");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Apply Interest");
            System.out.println("7. Exit");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        sc.nextLine();
                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Acc No: ");
                        accNo = sc.nextInt();

                        System.out.print("Balance: ");
                        double bal = sc.nextDouble();

                        controller.createAccount(name, accNo, bal);
                        System.out.println("✅ Account Created");
                        break;

                    case 2:
                        System.out.print("Amount: ");
                        controller.deposit(accNo, sc.nextDouble());
                        break;

                    case 3:
                        System.out.print("Amount: ");
                        controller.withdraw(accNo, sc.nextDouble());
                        break;

                    case 4:
                        controller.showBalance(accNo);
                        break;

                    case 5:
                        controller.showHistory(accNo);
                        break;

                    case 6:
                        controller.applyInterest(accNo);
                        break;

                    case 7:
                        return;
                }

            } catch (Exception e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
    }
}