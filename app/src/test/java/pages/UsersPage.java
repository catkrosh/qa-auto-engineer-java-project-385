package pages;

import com.google.common.collect.Table;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UsersPage extends TablePage {
    public void openUsersPage() {
        findAndClick(By.cssSelector("a[role='menuitem'][href='#/users']"));
    }

    public boolean isUsersPage() {
        return urlEndsWith("users");
    }

    public boolean isUserCreatePage() {
        return urlEndsWith("users/create");
    }

    public boolean createOrUpdateUser(String email, String first, String last) {
        return createOrUpdateEntry(Map.of("email", email, "firstName", first, "lastName", last));
    }

    public boolean hasCreateOrUpdateError() {
        return hasElement(By.cssSelector("div.ra-input-email p.MuiFormHelperText-root.Mui-error"));
    }

   public boolean isEditUser(String id) {
        return urlEndsWith("users/" + id);
   }
}
