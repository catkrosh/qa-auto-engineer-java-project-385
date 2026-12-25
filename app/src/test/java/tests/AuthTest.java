package tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import pages.DriverManager;
import pages.LoginPage;

public class AuthTest {
    @Test
    public void testLoginPage() {
        try (var manager = new DriverManager()) {
            var page = new LoginPage();
            page.open();
            assertTrue(page.login("foo", "bar"));
            assertTrue(page.isLoggedIn());
            assertTrue(page.logout());
            assertFalse(page.isLoggedIn());
        }
    }
}
