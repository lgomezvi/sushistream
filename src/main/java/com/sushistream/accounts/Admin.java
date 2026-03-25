package com.sushistream.accounts;

public class Admin extends Account {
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
