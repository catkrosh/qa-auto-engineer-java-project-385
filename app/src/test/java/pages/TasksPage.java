package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TasksPage extends ContentPage {
    public TasksPage() {
        super("tasks");
    }

    public void clickInput(String label) {
        //        findAndClick(By.cssSelector("input[name='"+label+"_id']"));

        findAndClick(By.cssSelector("div.ra-input-" + label + "_id div.MuiInputBase-root"));
    }

    public boolean pickInput(int i) {
        var elements = findElements(By.cssSelector("ul[role='listbox'] li[role='option']"));
        if (i >= elements.size()) return false;

        elements.get(i).click();
        return true;
    }

    public boolean pickInput(String value) {
        var elements = findElements(By.cssSelector("ul[role='listbox'] li[role='option']"));
        for (var element : elements) {
            if (element.getText().equals(value)) {
                element.click();
                return true;
            }
        }

        return false;
    }

    public List<String> getDropDownContent(String label) {
        clickInput(label);

        var elements = findElements(By.cssSelector("ul[role='listbox'] li[role='option']"));

        var values = elements.stream().map(WebElement::getText).toList();

        pickInput(0);

        return values;
    }

    public boolean pickDropDown(String label, int i) {
        clickInput(label);
        return pickInput(i);
    }

    public boolean pickDropDown(String label, String value) {
        clickInput(label);
        return pickInput(value);
    }

    public void fillRequiredInputs(int assignee_i, String title, String status) {
        if (!pickDropDown("assignee", assignee_i))
            throw new RuntimeException("Unable to pick assignee");
        findAndType(By.name("title"), title);
        if (!pickDropDown("status", status)) throw new RuntimeException("Unable to pick status");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));
        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        By.cssSelector("ul[role='listbox']")));

        findAndClick(By.xpath("//button[@aria-label='Save']"));
    }

    public Map<String, String> mapStatuses() {
        var statusMap = new HashMap<String, String>();

        var columns = findElements(By.xpath("//div[@data-rfd-droppable-id]/.."));

        int i = 0;
        for (var column : columns) {
            var header = column.findElement(By.xpath("./h6"));
            var id =
                    column.findElement(By.xpath("./div[@data-rfd-droppable-id]"))
                            .getAttribute("data-rfd-droppable-id");
            statusMap.put(header.getText(), id);
            i++;
        }

        return statusMap;
    }

    public List<String> getCards(String status) {
        var statusMap = mapStatuses();
        var result = new ArrayList<String>();

        var cards =
                findElements(
                        By.cssSelector(
                                "div[data-rfd-droppable-id='"
                                        + statusMap.get(status)
                                        + "'] div[data-rfd-draggable-id]"));

        for (var card : cards) {
            var name = card.findElement(By.cssSelector("div.MuiTypography-h5")).getText();
            result.add(name);
        }

        return result;
    }

    public void pickFilter(String name, int i) throws InterruptedException {
        if (!pickDropDown(name, i)) throw new RuntimeException("Failed to pick filter " + name);
        Thread.sleep(1000);
    }

    public void pickFilter(String name, String value) throws InterruptedException {
        if (!pickDropDown(name, value)) throw new RuntimeException("Failed to pick filter " + name);
        Thread.sleep(1000);
    }

    public void openEditTicket(String name) {
        var cards = findElements(By.cssSelector("div[data-rfd-draggable-id]"));

        for (var card : cards) {
            var cardName = card.findElement(By.cssSelector("div.MuiTypography-h5")).getText();
            if (cardName.equals(name)) {
                card.findElement(By.cssSelector("a[aria-label='Edit']")).click();
                return;
            }
        }
    }

    public void dragTicket(String name, String to) {
        var statusMap = mapStatuses();
        var cards = findElements(By.cssSelector("div[data-rfd-draggable-id]"));

        for (var card : cards) {
            var cardName = card.findElement(By.cssSelector("div.MuiTypography-h5")).getText();
            if (cardName.equals(name)) {
                var destination =
                        findElement(
                                By.cssSelector(
                                        "div[data-rfd-droppable-id='" + statusMap.get(to) + "']"));
                new Actions(driver)
                        .clickAndHold(card)
                        .moveByOffset(0, -5)
                        .pause(Duration.ofMillis(100))
                        .moveToElement(destination)
                        .release()
                        .pause(Duration.ofMillis(400))
                        .perform();

                return;
            }
        }

        throw new RuntimeException("no such card " + name);
    }

    public boolean isColumnEmpty(String status) {
        var statusMap = mapStatuses();
        var result = new ArrayList<String>();

        var locator =
                By.cssSelector(
                        "div[data-rfd-droppable-id='"
                                + statusMap.get(status)
                                + "'] div[data-rfd-draggable-id]");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));

        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));

        return true;
    }
}
