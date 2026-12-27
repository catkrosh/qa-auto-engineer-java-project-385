package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TablePage extends ContentPage {
    protected Map<String, Integer> header;

    public TablePage(String page_identifier) {
        super(page_identifier);
    }

    public boolean isEditElement(String id) {
        return urlEndsWith(page_identifier + "/" + id);
    }

    public boolean isEmpty() {
        try {
            var wait = new WebDriverWait(driver, Duration.ofSeconds(2));
            wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.cssSelector("div.RaEmpty-message")));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean createOrUpdateEntry(Map<String, String> fields) {
        for (var field : fields.entrySet()) {
            findAndType(By.name(field.getKey()), field.getValue());
        }

        findAndClick(By.xpath("//button[@aria-label='Save']"));

        for (var field : fields.entrySet()) {
            if (hasElement(
                    By.cssSelector(
                            "div.ra-input-"
                                    + field.getKey()
                                    + " p.MuiFormHelperText-root.Mui-error"))) return false;
        }

        return true;
    }

    public Map<String, Integer> getHeaderFields() {
        if (header != null) return header;

        var element = findElement(By.cssSelector("thead.RaDatagrid-thead tr.RaDatagrid-headerRow"));

        header = new HashMap<String, Integer>();

        int i = 0;
        for (var th : element.findElements(By.cssSelector("th"))) {
            header.put(th.getText(), i);
            i++;
        }

        return header;
    }

    public List<Map<String, String>> getTableData() {
        var table_data = new ArrayList<Map<String, String>>();

        if (!isEmpty()) {
            var header = getHeaderFields();

            var table = findElement(By.cssSelector("tbody.RaDatagrid-tbody"));

            for (var tr : table.findElements(By.xpath("./tr"))) {
                var tds = tr.findElements(By.xpath("./td"));

                var values = new HashMap<String, String>();

                for (var field : header.entrySet()) {
                    values.put(field.getKey(), tds.get(field.getValue()).getText());
                }

                table_data.add(values);
            }
        }

        return table_data;
    }

    public void openEditEntry(String id) {
        var fields = getHeaderFields();
        var table = findElement(By.cssSelector("tbody.RaDatagrid-tbody"));

        for (var tr : table.findElements(By.xpath("./tr"))) {
            var tds = tr.findElements(By.xpath("./td"));

            var tr_id = tds.get(fields.get("Id")).getText();

            if (tr_id.equals(id)) {
                tr.click();
                return;
            }
        }
    }

    public void markEntry(String id) {
        var fields = getHeaderFields();
        var table = findElement(By.cssSelector("tbody.RaDatagrid-tbody"));

        for (var tr : table.findElements(By.xpath("./tr"))) {
            var tds = tr.findElements(By.xpath("./td"));

            var tr_id = tds.get(fields.get("Id")).getText();

            if (tr_id.equals(id)) {
                tds.getFirst().click();
                return;
            }
        }
    }

    public void deleteEntry(String id) throws InterruptedException {
        markEntry(id);
        Thread.sleep(500);
        clickDelete();
    }

    public void deleteAllEntries() throws InterruptedException {
        findAndClick(By.cssSelector("thead.RaDatagrid-thead span.select-all"));
        Thread.sleep(500);
        clickDelete();
    }
}
