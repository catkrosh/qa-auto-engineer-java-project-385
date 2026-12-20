package tests;

import org.junit.jupiter.api.Test;
import pages.BasePage;
import pages.DriverManager;

public class BaseUiTest {

    @Test
    public void testBasePage () {
        try (var manager = new DriverManager()) {
            var page = new BasePage();
            page.open();
        }
    }
}
