package tests;

import org.junit.jupiter.api.Test;
import pages.DriverManager;
import pages.LoginPage;
import pages.StatusesPage;

import static org.junit.jupiter.api.Assertions.*;

public class StatusesTest {
    @Test
    public void testStatuses () throws InterruptedException {
        try (var manager = new DriverManager()) {
            var login = new LoginPage();
            login.open();

            if (!login.isLoggedIn()) {
                login.login("foo", "bar");
            }

            assertTrue(login.isLoggedIn());

            var statusesPage = new StatusesPage();
            statusesPage.openPage();
            assertTrue(statusesPage.isPage());

            var fields = statusesPage.getHeaderFields();

            assertTrue(fields.containsKey("Name"));
            assertTrue(fields.containsKey("Slug"));



            var table_size = statusesPage.getTableData().size();

            statusesPage.openCreatePage();
            assertTrue(statusesPage.isElementCreatePage());

            assertTrue(statusesPage.createOrUpdateStatus("Obsolete", "obsolete"));
            assertTrue(statusesPage.openPage());


            var statuses = statusesPage.getTableData();
            assertEquals(table_size + 1, statuses.size());

            var last = statuses.getLast();
            assertEquals("Obsolete", last.get("Name"));
            assertEquals("obsolete", last.get("Slug"));

            statusesPage.openEditEntry(last.get("Id"));
            statusesPage.isEditElement(last.get("Id"));

            assertTrue(statusesPage.createOrUpdateStatus("None", "none"));

            statusesPage.openPage();
            var new_last = statusesPage.getTableData().getLast();

            assertEquals("None", new_last.get("Name"));
            assertEquals("none", new_last.get("Slug"));

            statusesPage.deleteEntry(new_last.get("Id"));
            assertEquals(table_size, statusesPage.getTableData().size());

            statusesPage.deleteAllEntries();
            assertTrue(statusesPage.isEmpty());
        }
    }
}
