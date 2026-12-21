package pages;

import org.openqa.selenium.By;

import java.util.Map;

public class StatusesPage extends TablePage {
    public StatusesPage() {
        super("task_statuses");
    }

    public boolean createOrUpdateStatus(String name, String slug) {
        return createOrUpdateEntry(Map.of("name", name, "slug", slug));
    }
}
