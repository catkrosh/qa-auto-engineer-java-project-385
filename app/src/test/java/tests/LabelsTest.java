package tests;

import org.junit.jupiter.api.Test;
import pages.DriverManager;
import pages.LabelsPage;
import pages.LoginPage;
import pages.StatusesPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LabelsTest {
    @Test
    public void testStatuses () throws InterruptedException {
        try (var manager = new DriverManager()) {
            var login = new LoginPage();
            login.open();

            if (!login.isLoggedIn()) {
                login.login("foo", "bar");
            }

            assertTrue(login.isLoggedIn());

            var labelsPage = new LabelsPage();
            labelsPage.openPage();
            assertTrue(labelsPage.isPage());

            var fields = labelsPage.getHeaderFields();

            assertTrue(fields.containsKey("Name"));

            var table_size = labelsPage.getTableData().size();

            labelsPage.openCreatePage();
            assertTrue(labelsPage.isElementCreatePage());

            assertTrue(labelsPage.createOrUpdateLabel("epic"));
            assertTrue(labelsPage.openPage());

            var statuses = labelsPage.getTableData();
            assertEquals(table_size + 1, statuses.size());

            var last = statuses.getLast();
            assertEquals("epic", last.get("Name"));

            labelsPage.openEditEntry(last.get("Id"));
            labelsPage.isEditElement(last.get("Id"));

            assertTrue(labelsPage.createOrUpdateLabel("rnd"));

            labelsPage.openPage();
            var new_last = labelsPage.getTableData().getLast();

            assertEquals("rnd", new_last.get("Name"));

            labelsPage.deleteEntry(new_last.get("Id"));
            assertEquals(table_size, labelsPage.getTableData().size());

            labelsPage.deleteAllEntries();
            assertTrue(labelsPage.isEmpty());
        }
    }
}
