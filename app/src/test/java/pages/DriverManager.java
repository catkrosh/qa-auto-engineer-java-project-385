package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class DriverManager implements AutoCloseable {
    private static WebDriver driver;

    private static void create() {
        ChromeOptions options = new ChromeOptions();
        //options.addArguments("--remote-debugging-port=9222");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--remote-debugging-pipe");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    }

    public static WebDriver get() {
        if (driver == null)
            create();
        return driver;
    }

    @Override
    public void close() {
        if (driver != null)
            driver.quit();
        driver = null;
    }
}
