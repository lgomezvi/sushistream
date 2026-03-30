package com.sushistream.accounts;

public class Account {
    private final String username;
    private String password;

    public Account(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public boolean authenticate(String password) {
        return this.password.equals(password);
    }

    protected void setPassword(String password) {
        this.password = password;
    }
}
