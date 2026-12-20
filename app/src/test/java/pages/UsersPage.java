package pages;

import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UsersPage extends BasePage{
    public void openUsersPage() {
        findAndClick(By.cssSelector("a[role='menuitem'][href='#/users']"));
    }

    public boolean isUsersPage() {
        return urlEndsWith("users");
    }

    public boolean openAddUserPage() {
        var button = findElement(By.xpath("//a[@aria-label='Create']"));

        if(button == null) {
            button = findElement(By.cssSelector("a[aria-label='Create'][href='#/users/create']"));

            if(button == null)
                return false;
        }
        button.click();

        return true;
    }

    public boolean isUserCreatePage() {
        return urlEndsWith("users/create");
    }

    public boolean createOrUpdateUser(String email, String first, String last) {
        return findAndType(By.name("email"), email)
                && findAndType(By.name("firstName"), first)
                && findAndType(By.name("lastName"), last)
                && findAndClick(By.xpath("//button[@aria-label='Save']"));
    }

    public boolean hasCreateOrUpdateError() {
        return hasElement(By.cssSelector("div.ra-input-email p.MuiFormHelperText-root.Mui-error"));
    }

    public Map<String, Integer> getHeader() {
        var header = findElement(By.cssSelector("thead.RaDatagrid-thead tr.RaDatagrid-headerRow"));

        var fields = new HashMap<String, Integer>();

        int i = 0;
        for(var th : header.findElements(By.cssSelector("th"))) {
            fields.put(th.getText(), i);
            i++;
        }

        return fields;
    }

    public  boolean isEmpty() {
        return !findElements(By.cssSelector("div.RaEmpty-message")).isEmpty();
    }

   public List<String[]> getUsers() {
       var users = new ArrayList<String[]>();

       if(!isEmpty()) {
           var fields = getHeader();

           var table = findElement(By.cssSelector("tbody.RaDatagrid-tbody"));


           for (var tr : table.findElements(By.xpath("./tr"))) {
               var tds = tr.findElements(By.xpath("./td"));

               var id = tds.get(fields.get("Id")).getText();
               var email = tds.get(fields.get("Email")).getText();
               var first = tds.get(fields.get("First name")).getText();
               var last = tds.get(fields.get("Last name")).getText();

               users.add(new String[]{id, email, first, last});
           }
       }

        return users;
   }

   public void openEditUser(String id) {
       var fields = getHeader();
       var table = findElement(By.cssSelector("tbody.RaDatagrid-tbody"));

       for(var tr : table.findElements(By.xpath("./tr"))) {
           var tds = tr.findElements(By.xpath("./td"));

           var tr_id = tds.get(fields.get("Id")).getText();

           if(tr_id.equals(id)) {
               tr.click();
               return;
           }
       }
   }

   public boolean isEditUser(String id) {
        return urlEndsWith("users/" + id);
   }

    public void markUser(String id) {
        var fields = getHeader();
        var table = findElement(By.cssSelector("tbody.RaDatagrid-tbody"));

        for(var tr : table.findElements(By.xpath("./tr"))) {
            var tds = tr.findElements(By.xpath("./td"));

            var tr_id = tds.get(fields.get("Id")).getText();

            if(tr_id.equals(id)) {
                tds.getFirst().click();
                return;
            }
        }
    }

    public void clickDelete() throws InterruptedException {
        findAndClick(By.cssSelector("button[aria-label='Delete']"));
        Thread.sleep(2000);
    }

    public void deleteUser(String id) throws InterruptedException {
        markUser(id);
        clickDelete();
    }

    public void deleteAllUsers() throws InterruptedException {
        findAndClick(By.cssSelector("thead.RaDatagrid-thead span.select-all"));
        clickDelete();
    }
}
