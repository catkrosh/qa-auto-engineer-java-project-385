package tests;

import org.junit.jupiter.api.Test;
import org.junit.platform.commons.io.Resource;
import pages.DriverManager;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AuthTest {
    @Test
    public void testLoginPage () {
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
