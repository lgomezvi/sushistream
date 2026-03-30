package com.sushistream.persistence;

import com.sushistream.accounts.Admin;
import com.sushistream.accounts.Player;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class AccountData {

    private final Map<String, Player> players = new ConcurrentHashMap<>();
    private final Map<String, Admin> admins = new ConcurrentHashMap<>();

    public Map<String, Player> getPlayers() {
        return players;
    }

    public Map<String, Admin> getAdmins() {
        return admins;
    }
}
