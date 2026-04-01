package com.sushistream.auth;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.sushistream.accounts.Player;

public class AccountServiceTest {

    private AccountService accountService;

    @BeforeEach
    void setUp() {
        // Stub: service that manages the accounts.json backend
        accountService = new AccountService();
    }

    @Test
    void testAdminPasswordValidationSuccess() {
        assertTrue(accountService.validateAdminPassword("ADMIN_PASSWORD_CONST_STUB"), "Admin validation should succeed with correct hardcoded password.");
    }

    @Test
    void testAdminPasswordValidationFailure() {
        assertFalse(accountService.validateAdminPassword("wrong_password"), "Admin validation should fail with incorrect password.");
    }

    @Test
    void testCreateAccountUniqueUsername() {
        boolean created = accountService.createAccount("NewUser123", "password123");
        assertTrue(created, "Account should be created successfully for a unique username.");
    }

    @Test
    void testCreateAccountDuplicateUsernameBanned() {
        // First creation
        accountService.createAccount("TakenUsername", "pass1");
        
        // Second attempt
        boolean created = accountService.createAccount("TakenUsername", "pass2");
        assertFalse(created, "Account creation should fail if username already exists.");
    }

    @Test
    void testResetPasswordSuccess() {
        accountService.createAccount("UserToReset", "oldPassword");
        
        boolean resetSuccess = accountService.resetPassword("UserToReset", "newPassword");
        assertTrue(resetSuccess, "Password reset should return true for an existing user.");
        
        // This assumes the service exposes a verifier
        assertTrue(accountService.validateUserLogin("UserToReset", "newPassword"), "User should be able to login with the new password.");
    }

    @Test
    void testResetPlayerStatisticsPreservesLevelProgress() {
        // 1. Create User
        accountService.createAccount("VeteranPlayer", "pass");
        Player player = accountService.getPlayer("VeteranPlayer");

        // 2. Simulate Playing
        // We set dummy methods assuming they will exist in the real backend Player object
        player.setHighestLevelUnlocked(3);
        
        // We assume generic stats object might have actual fields soon, or tracked in AccountService directly
        // Currently 'Object stats' in Player.java. The rubric demands explicit zeroing:
        accountService.simulateGameCompletion("VeteranPlayer", 55.0, 95.0, 10); // WPM, Accuracy, Errors
        
        // 3. Admin Reset Action
        accountService.resetPlayerStatistics("VeteranPlayer");

        // 4. Asserts
        Player resetPlayer = accountService.getPlayer("VeteranPlayer");
        assertEquals(3, resetPlayer.getHighestLevelUnlocked(), "CRITICAL: Highest level unlocked MUST be preserved during stat reset.");
        
        // Zeros check - assume these getters will be implemented per your specs
        assertEquals(0.0, accountService.getAverageWPM("VeteranPlayer"), "Average WPM should be zeroed.");
        assertEquals(0.0, accountService.getAccuracyPercentage("VeteranPlayer"), "Accuracy should be zeroed.");
        assertEquals(0, accountService.getErrorCount("VeteranPlayer"), "Error count should be zeroed.");
    }

    // --- Boundary Edge Cases ---

    @Test
    void testCreateAccountSetsCorrectDefaultValues() {
        accountService.createAccount("NewbieTest", "pass123");
        Player newbornPlayer = accountService.getPlayer("NewbieTest");

        assertNotNull(newbornPlayer, "Player object should not be null.");
        assertEquals(0L, newbornPlayer.getPoints(), "A brand new player must start with zero points/currency per specs.");
        assertEquals(0.0, accountService.getAverageWPM("NewbieTest"), "A brand new player must start with zero WPM.");
        assertEquals(0.0, accountService.getAccuracyPercentage("NewbieTest"), "A brand new player must start with zero accuracy.");
        
        assertTrue(newbornPlayer.isMusicEnabled(), "Settings must default to ON for new accounts.");
        assertTrue(newbornPlayer.isSfxEnabled(), "Settings must default to ON for new accounts.");
        
        assertNotNull(newbornPlayer.getOwnedAccessories(), "Owned inventory collection must be instantiated, not null.");
    }
}
