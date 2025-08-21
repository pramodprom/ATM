package Atm;

import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<String, Account> accounts = new HashMap<>();

    public Bank() {
        // Demo accounts
        accounts.put("user1", new Account("user1", "1234", 5000));
        accounts.put("user2", new Account("user2", "5678", 3000));
        accounts.put("user3", new Account("user3", "9999", 10000));
    }

    public Account authenticate(String userId, String pin) {
        Account acc = accounts.get(userId);
        if (acc != null && acc.getPin().equals(pin)) {
            return acc;
        }
        return null;
    }

    public Account getAccount(String userId) {
        return accounts.get(userId);
    }
}
