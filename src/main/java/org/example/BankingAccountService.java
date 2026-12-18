package org.example;

import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class BankingAccountService implements AccountService {

    private final HashMap<String, ArrayList<Account>> users = new HashMap<>();

BEGIN
    getBalance -> SELECT
            UPDATE
    getBalance -> SELECT
            ------
    getBalance -> SELECT
COMMIT


    ArrayList<Account> accounts = users.get(userId);
    ------
    users.put(userId, accountForNewUser);

    @Override
    public String openAccount(String userId, BigDecimal balance) {
        ArrayList<Account> accounts = users.get(userId);
        String accountId = UUID.randomUUID().toString();
        if (accounts == null) {
            Account account = new Account(userId, accountId, balance);
            ArrayList accountForNewUser = new ArrayList();
            accountForNewUser.add(account);
            users.put(userId, accountForNewUser);
        } else {
            Account newAccount = new Account(userId, accountId, balance);
            accounts.add(newAccount);
        }
        return accountId;
    }

    @Override
    public BigDecimal getBalance(String accountNumber) {
        return users.get(accountNumber);
    }
}
