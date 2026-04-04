package com.sushistream.auth;

import com.sushistream.accounts.Account;
import com.sushistream.accounts.Player;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    @Test
    public void testValidAndInvalidLogins() {
        Map<String, Account> testAccounts = new HashMap<>();
        testAccounts.put("testuser", new Player("testuser", "correctpass"));

        Login login = new Login(testAccounts);

        // Valid
        assertTrue(login.attemptLogin("testuser", "correctpass"));

        // Invalid password
        assertFalse(login.attemptLogin("testuser", "wrongpass"));

        // Non-existent user
        assertFalse(login.attemptLogin("missinguser", "anypass"));

        // Null checks
        assertFalse(login.attemptLogin(null, "pass"));
        assertFalse(login.attemptLogin("testuser", null));
        assertFalse(login.attemptLogin("", "pass"));
    }
}
