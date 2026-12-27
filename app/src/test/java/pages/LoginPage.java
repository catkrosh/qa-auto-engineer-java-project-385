package pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    public boolean login(String username, String password) {
        findAndType("username", username);
        findAndType("password", password);

        findAndClick(By.className("RaLoginForm-button"));

        return true;
    }

    public boolean logout() {
        var avatar = findElement(By.className("MuiAvatar-img"));

        if (avatar == null) {
            return false;
        }

        avatar.click();

        var button = findElement(By.className("logout"));

        if (button == null) {
            return false;
        }

        button.click();

        return true;
    }

    public boolean isLoggedIn() {
        return hasElementCss("div#main-content");
    }
}
