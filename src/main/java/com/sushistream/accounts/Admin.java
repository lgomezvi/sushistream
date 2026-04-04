package com.sushistream.accounts;

/**
 * Administrative account with access to player management actions.
 * Admins inherit the player model so they can be managed through the same account store.
 * @author Laura Gomez
 */
public class Admin extends Player {
    public Admin(String username, String password) {
        super(username, password);
    }

    public void resetPlayerPassword(Player player, String newPass) {
        if (player == null || newPass == null) {
            return;
        }
        player.updatePassword(newPass);
    }

    public void resetPlayerStats(Player player) {
        if (player == null) {
            return;
        }
        player.resetStats();
    }

    public void resetLeaderboard(Object board) {
        if (board == null) {
            return;
        }
        // Leaderboard class will be wired once implemented.
    }

    public void updatePassword(String newPassword) {
        if (newPassword == null) {
            return;
        }
        setPassword(newPassword);
    }
}
