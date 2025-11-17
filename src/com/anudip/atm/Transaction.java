package com.anudip.atm;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    private final String type;
    private final BigDecimal amount;
    private final LocalDateTime timestamp;

    public Transaction(String type, BigDecimal amount, LocalDateTime timestamp) {
        this.type = type;
        this.amount = amount;
        this.timestamp = timestamp;
    }

    public String toString() {
        return timestamp + " | " + type + " | " + amount;
    }
}
