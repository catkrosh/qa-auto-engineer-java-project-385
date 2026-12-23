package pages;

import org.openqa.selenium.By;

public class ContentPage extends BasePage {
    protected final String page_identifier;

    ContentPage(String page_identifier) {
        this.page_identifier = page_identifier;
    }

    public boolean isPage() {
        return urlEndsWith(page_identifier);
    }

    public boolean openPage() {
        findAndClick(By.cssSelector("a[role='menuitem'][href='#/"+page_identifier+"']"));

        return isPage();
    }

    public boolean openCreatePage() {

        var button = findElements(By.cssSelector("a[aria-label='Create']"));

        button.get(0).click();

        return true;
    }

    public boolean isElementCreatePage() {
        return urlEndsWith(page_identifier+"/create");
    }

    public void clickSave() {
        findAndClick(By.xpath("//button[@aria-label='Save']"));
    }

    public void clickDelete() throws InterruptedException {
        findAndClick(By.xpath("//button[@aria-label='Delete']"));
        Thread.sleep(1000);

    }
}
