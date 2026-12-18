package org.example;

import java.math.BigDecimal;

public interface AccountService {
    public String openAccount(String userId, BigDecimal balance);

    public BigDecimal getBalance(String accountNumber);
}
