package pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    public boolean login(String username, String password) {
        var uname = findElement(By.name("username"));
        var pass = findElement(By.name("password"));
        var button = findElement(By.className("RaLoginForm-button"));

        if(uname == null || pass == null || button == null) {
            return false;
        }

        uname.sendKeys(username);
        pass.sendKeys(password);
        button.click();

        return true;
    }

    public boolean logout() {
        var avatar = findElement(By.className("MuiAvatar-img"));

        if(avatar == null) {
            return false;
        }

        avatar.click();

        var button = findElement(By.className("logout"));

        if(button == null) {
            return false;
        }

        button.click();

        return true;
    }

    public boolean isLoggedIn() {
        System.out.println(getUrl());
        return !getUrl().endsWith("login");
    }
}
