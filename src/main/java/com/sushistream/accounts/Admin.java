package com.sushistream.accounts;

/**
 * Administrative account with access to player management actions.
 * Admins inherit the player model so they can be managed through the same account store.
 * @author Laura Gomez
 */
// Administrative account that extends Player with player-management capabilities.
public class Admin extends Player {
    /**
     * Constructor for an admin account with the given username and password.
     * @param username the username for the new admin account
     * @param password the password for the new admin account
     */
    public Admin(String username, String password) {
        super(username, password);
    }

    /**
     * Updates this admin's own password.
     * Does nothing if the newPassword argument is null.
     * @param newPassword the new password to set for this admin
     */
    public void updatePassword(String newPassword) {
        if (newPassword == null) {
            return;
        }
        setPassword(newPassword);
    }
}
