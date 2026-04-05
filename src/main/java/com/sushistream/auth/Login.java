package com.sushistream.auth;

import com.sushistream.accounts.Account;
import java.util.Map;

/**
 * Credential checker that validates a username and password against an in-memory account map.
 * @author Laura Gomez
 */
public class Login {

    // Lookup table used to resolve a username string to its Account object during authentication:
    private final Map<String, ? extends Account> accountsByUsername;

    /**
     * Constructs a Login checker backed by the given account map.
     * @param accountsByUsername a map from username strings to Account objects used for lookups
     */
    public Login(Map<String, ? extends Account> accountsByUsername) {
        this.accountsByUsername = accountsByUsername;
    }

    /**
     * Attempts to authenticate a user with the given username and password.
     * Returns false immediately if either argument is null or the username is blank.
     * @param username the username to look up
     * @param password the password to verify
     * @return true if the credentials match an existing account, false otherwise
     */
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
