package tests;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import pages.BasePage;
import pages.DriverManager;
import pages.LoginPage;
import pages.UsersPage;

import static org.junit.jupiter.api.Assertions.*;

public class UsersTest {

    @Test
    public void testBasePage () throws InterruptedException {
        try (var manager = new DriverManager()) {
            var login = new LoginPage();
            login.open();

            if (!login.isLoggedIn()) {
                login.login("foo", "bar");
            }

            assertTrue(login.isLoggedIn());

            var usersPage = new UsersPage();
            usersPage.openUsersPage();
            assertTrue(usersPage.isUsersPage());

            var fields = usersPage.getHeaderFields();

            assertTrue(fields.containsKey("Email"));
            assertTrue(fields.containsKey("First name"));
            assertTrue(fields.containsKey("Last name"));

            var users = usersPage.getTableData();
            assertEquals(8, users.size());

            usersPage.openCreatePage();

            assertTrue(usersPage.isUserCreatePage());

            assertTrue(usersPage.createOrUpdateUser("mail@example.com", "Robert", "Robertson"));
            usersPage.openUsersPage();
            assertTrue(usersPage.isUsersPage());

            users = usersPage.getTableData();
            assertEquals(9, users.size());

            var last = users.getLast();
            assertEquals("mail@example.com", last.get("Email"));
            assertEquals("Robert", last.get("First name"));
            assertEquals("Robertson", last.get("Last name"));

            usersPage.openEditEntry(last.get("Id"));
            usersPage.isEditUser(last.get("Id"));

            assertTrue(usersPage.createOrUpdateUser("another@example.com", "Bob", "Bobson"));

            users = usersPage.getTableData();
            last = users.getLast();
            assertEquals("another@example.com", last.get("Email"));
            assertEquals("Bob", last.get("First name"));
            assertEquals("Bobson", last.get("Last name"));

            usersPage.openEditEntry(last.get("Id"));
            usersPage.isEditUser(last.get("Id"));
            assertFalse(usersPage.createOrUpdateUser("mail", "Bob", "Bobson"));

            usersPage.openUsersPage();

            usersPage.deleteEntry(last.get("Id"));
            users = usersPage.getTableData();
            last = users.getLast();
            assertEquals(8, users.size());
            assertEquals("8", last.get("Id"));

            usersPage.deleteAllEntries();
            assertTrue(usersPage.isEmpty());
        }
    }
}
