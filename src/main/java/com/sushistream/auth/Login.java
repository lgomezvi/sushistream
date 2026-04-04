package com.sushistream.auth;

import com.sushistream.accounts.Account;
import java.util.Map;

/**
 * Credential checker that validates a username and password against an in-memory account map.
 * @author Laura Gomez
 */
public class Login {

    private final Map<String, ? extends Account> accountsByUsername;

    public Login(Map<String, ? extends Account> accountsByUsername) {
        this.accountsByUsername = accountsByUsername;
    }

    public boolean attemptLogin(String username, String password) {
        if (username == null || username.isBlank() || password == null) {
            return false;
        }
        Account account = accountsByUsername.get(username);
        if (account == null) {
            return false;
        }
        return account.authenticate(password);
    }
}
