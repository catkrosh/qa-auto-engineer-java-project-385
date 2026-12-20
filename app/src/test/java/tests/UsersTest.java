package tests;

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

            var fields = usersPage.getHeader();

            assertTrue(fields.containsKey("Email"));
            assertTrue(fields.containsKey("First name"));
            assertTrue(fields.containsKey("Last name"));

            var users = usersPage.getUsers();
            assertEquals(8, users.size());

            usersPage.openAddUserPage();

            assertTrue(usersPage.isUserCreatePage());

            usersPage.createOrUpdateUser("mail@example.com", "Robert", "Robertson");
            usersPage.openUsersPage();
            assertTrue(usersPage.isUsersPage());

            users = usersPage.getUsers();
            assertEquals(9, users.size());

            var last = users.getLast();
            assertEquals("mail@example.com", last[1]);
            assertEquals("Robert", last[2]);
            assertEquals("Robertson", last[3]);

            usersPage.openEditUser(last[0]);
            usersPage.isEditUser(last[0]);

            usersPage.createOrUpdateUser("another@example.com", "Bob", "Bobson");
            assertFalse(usersPage.hasCreateOrUpdateError());

            users = usersPage.getUsers();
            last = users.getLast();
            assertEquals("another@example.com", last[1]);
            assertEquals("Bob", last[2]);
            assertEquals("Bobson", last[3]);

            usersPage.openEditUser(last[0]);
            usersPage.isEditUser(last[0]);
            usersPage.createOrUpdateUser("mail", "Bob", "Bobson");
            assertTrue(usersPage.hasCreateOrUpdateError());

            usersPage.openUsersPage();

            usersPage.deleteUser(last[0]);
            users = usersPage.getUsers();
            last = users.getLast();
            assertEquals(8, users.size());
            assertEquals("8", last[0]);

            usersPage.deleteAllUsers();
            assertTrue(usersPage.isEmpty());
        }
    }
}
