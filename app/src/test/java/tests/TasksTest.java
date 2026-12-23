package tests;

import org.junit.jupiter.api.Test;
import pages.DriverManager;
import pages.LoginPage;
import pages.TasksPage;
import pages.UsersPage;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TasksTest {
    @Test
    public void testTasksPage () throws InterruptedException {
        try (var manager = new DriverManager()) {
            var login = new LoginPage();
            login.open();

            if (!login.isLoggedIn()) {
                login.login("foo", "bar");
            }

            assertTrue(login.isLoggedIn());

            var tasksPage = new TasksPage();
            assertTrue(tasksPage.openPage());


            var status_map = tasksPage.mapStatuses();

            tasksPage.openCreatePage();
            tasksPage.fillRequiredInputs(1, "foo", "Draft");

            tasksPage.openPage();

            var cards = tasksPage.getCards("Draft");

            assertTrue(cards.contains("foo"));

            tasksPage.pickFilter("status", "To Review");
            assertTrue(tasksPage.getCards("Draft").isEmpty());
            tasksPage.pickFilter("status", "");
            assertEquals(cards.size(), tasksPage.getCards("Draft").size());

            tasksPage.pickFilter("assignee", 1);
            assertTrue(cards.size() != tasksPage.getCards("Draft").size());
            tasksPage.pickFilter("assignee", "");
            assertEquals(cards.size(), tasksPage.getCards("Draft").size());


            tasksPage.pickFilter("label", "critical");
            assertTrue(cards.size() != tasksPage.getCards("Draft").size());
            tasksPage.pickFilter("label", "");
            assertEquals(cards.size(), tasksPage.getCards("Draft").size());

            tasksPage.openEditTicket("foo");
            tasksPage.findAndType("title", "bar");
            tasksPage.clickSave();
            cards = tasksPage.getCards("Draft");

            assertTrue(cards.contains("bar"));
            assertFalse(cards.contains("foo"));

            tasksPage.dragTicket("bar", "To Review");

            assertTrue(tasksPage.getCards("To Review").contains("bar"));
            assertFalse(tasksPage.getCards("Draft").contains("bar"));

            tasksPage.openEditTicket("bar");
            tasksPage.clickDelete();
            assertFalse(tasksPage.getCards("To Review").contains("bar"));


        }
    }
}


