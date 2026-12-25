package pages;

import java.util.Map;

public class UsersPage extends TablePage {
    public UsersPage() {
        super("users");
    }

    public boolean createOrUpdateUser(String email, String first, String last) {
        return createOrUpdateEntry(Map.of("email", email, "firstName", first, "lastName", last));
    }
}
