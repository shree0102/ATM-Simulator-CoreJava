package com.anudip.atm;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ATM {

    private static Map<String, Account> accounts = new HashMap<>();

    public static void main(String[] args) {

        accounts.put("1111", new Account("1111", "1234", new BigDecimal("5000")));
        accounts.put("2222", new Account("2222", "5678", new BigDecimal("8000")));

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Card Number: ");
        String card = sc.nextLine();

        Account acc = accounts.get(card);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        boolean authenticated = false;
        while (!authenticated) {
            try {
                System.out.print("Enter PIN: ");
                String pin = sc.nextLine();
                acc.authenticate(pin);
                authenticated = true;
                System.out.println("Login successful!");
            } catch (AuthenticationException e) {
                System.out.println(e.getMessage());
                if (e.getMessage().contains("locked")) {
                    return;
                }
            }
        }

        while (true) {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int ch = Integer.parseInt(sc.nextLine());

            try {
                switch (ch) {
                    case 1:
                        System.out.println("Balance: " + acc.getBalance());
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        BigDecimal w = new BigDecimal(sc.nextLine());
                        acc.withdraw(w);
                        System.out.println("Withdrawal Successful!");
                        break;

                    case 3:
                        System.out.print("Enter amount: ");
                        BigDecimal d = new BigDecimal(sc.nextLine());
                        acc.deposit(d);
                        System.out.println("Deposit Successful!");
                        break;

                    case 4:
                        System.out.println("---- MINI STATEMENT ----");
                        for (Transaction t : acc.getTxHistory())
                            System.out.println(t);
                        break;

                    case 5:
                        System.out.println("Thank you!");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
