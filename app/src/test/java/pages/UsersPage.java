package pages;

import com.google.common.collect.Table;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UsersPage extends TablePage {
    public UsersPage() {
        super("users");
    }

    public boolean createOrUpdateUser(String email, String first, String last) {
        return createOrUpdateEntry(Map.of("email", email, "firstName", first, "lastName", last));
    }
}
