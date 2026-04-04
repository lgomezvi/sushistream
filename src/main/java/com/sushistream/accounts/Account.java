package com.sushistream.accounts;

/**
 * Base account record shared by players and admins.
 * Stores login credentials and exposes simple accessors for subclasses.
 * 
 * @author Laura Gomez
 */
public class Account {
    private final String username;
    private String password;

    /**
     * Constructor for an account with the given username and password.
     * @param username the username for the new account
     * @param password the password for the new account
     */
    public Account(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /**
     * Getter for the username of this account.
     * @return the username of this account
     */
    public String getUsername() {
        return username;
    }

    /**
     * Getter for the password of this account.
     * @return the password of this account
     */
    public String getPassword() {
        return password;
    }

    /**
     * Authenticate correct password.
     * @param password Password to authenticate 
     * @return true if the submitted password matches the account password, false otherwise
     */
    public boolean authenticate(String password) {
        return this.password.equals(password);
    }

    /**
     * Change password.
     * @param password New password
     */
    protected void setPassword(String password) {
        this.password = password;
    }
}
