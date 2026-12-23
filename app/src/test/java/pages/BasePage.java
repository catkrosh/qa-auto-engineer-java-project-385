package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.sql.Driver;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BasePage {
    protected WebDriver driver;
    protected String base_url;

    public BasePage() {
        //this.url = base_url + url;
        base_url = System.getenv("APP_BASE_URL");
        this.driver = DriverManager.get();
    }

    public void open(String url) {
        System.out.println(base_url);
        driver.get(base_url + url);
    }
    public void open() {
        open("");
    }

    public boolean hasElement(By locator) {
        return !findElements(locator).isEmpty();
    }

    public WebElement findElement(By locator) {
        return driver.findElement(locator);
    }

    public List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    public String getUrl() {
        return driver.getCurrentUrl();
    }

    public boolean urlEndsWith(String substring) {
        return getUrl().endsWith(substring);
    }

    public boolean findAndType(By locator, String text) {
        var element = findElement(locator);

        element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        element.sendKeys(Keys.BACK_SPACE);
        element.sendKeys(text);

        return true;
    }

    public boolean findAndType(String name, String text) {
        return findAndType(By.name(name), text);
    }

    public boolean findAndClick(By locator) {
       var wait = new WebDriverWait(driver, Duration.ofSeconds(2));
       var element = wait.until(ExpectedConditions.elementToBeClickable(locator));

       // var element = findElement(locator);

        element.click();
        return true;
    }
}
