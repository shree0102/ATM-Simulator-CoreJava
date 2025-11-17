package com.anudip.atm;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.Deque;

public class Account {
    private String cardNumber;
    private String pin;
    private BigDecimal balance;
    private boolean locked = false;
    private int failedAttempts = 0;
    private static final int MAX_FAILED = 3;
    private Deque<Transaction> txHistory = new ArrayDeque<>();

    public Account(String cardNumber, String pin, BigDecimal openingBalance) {
        this.cardNumber = cardNumber;
        this.pin = pin;
        this.balance = openingBalance;
    }

    public String getCardNumber() { return cardNumber; }

    public BigDecimal getBalance() { return balance; }

    public void authenticate(String enteredPin) throws AuthenticationException {
        if (locked)
            throw new AuthenticationException("Account is locked.");

        if (this.pin.equals(enteredPin)) {
            failedAttempts = 0;
            return;
        }
        failedAttempts++;
        if (failedAttempts >= MAX_FAILED) {
            locked = true;
            throw new AuthenticationException("Too many failed attempts. Account locked.");
        }
        throw new AuthenticationException("Invalid PIN. Attempts left: " + (MAX_FAILED - failedAttempts));
    }

    public void deposit(BigDecimal amount) {
        balance = balance.add(amount);
        txHistory.addLast(new Transaction("DEPOSIT", amount, LocalDateTime.now()));
    }

    public void withdraw(BigDecimal amount) throws InsufficientBalanceException {
        if (balance.compareTo(amount) < 0)
            throw new InsufficientBalanceException("Insufficient balance.");
        balance = balance.subtract(amount);
        txHistory.addLast(new Transaction("WITHDRAW", amount, LocalDateTime.now()));
    }

    public Deque<Transaction> getTxHistory() { return txHistory; }
}
