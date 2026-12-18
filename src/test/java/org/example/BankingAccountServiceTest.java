package org.example;

import org.example.exceptions.AccountNotFoundException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankingAccountServiceTest {

    private final BankingAccountService service = new BankingAccountService();

    @Test
    void createAccount() {
        String accountId = service.openAccount("1", BigDecimal.valueOf(10L));

        assertEquals(service.getBalance(accountId), BigDecimal.valueOf(10L));
    }

    @Test
    void createAccountWithBalanceLessThenZero() {
        assertThrows(IllegalArgumentException.class, () ->
                service.openAccount("1", BigDecimal.valueOf(-10L))
        );
    }

    @Test
    void getBalanceFromAccountNotExist() {
        assertThrows(AccountNotFoundException.class, () ->
                service.getBalance("000"));
    }

    @Test
    void providedWrongValues() {
        assertThrows(NullPointerException.class, () ->
                service.getBalance(null));
    }
}
