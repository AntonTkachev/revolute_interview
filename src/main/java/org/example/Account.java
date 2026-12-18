package org.example;

import java.math.BigDecimal;

public class Account {
    private String userId;
    private String accountId;
    private BigDecimal balance;

    public Account(String userId, String accountId, BigDecimal balance) {
        this.userId = userId;
        this.accountId = accountId;
        this.balance = balance;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}
