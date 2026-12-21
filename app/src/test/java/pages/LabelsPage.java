package pages;

import java.util.Map;

public class LabelsPage extends TablePage {
    public LabelsPage() {
        super("labels");
    }

    public boolean createOrUpdateLabel(String name) {
        return createOrUpdateEntry(Map.of("name", name));
    }
}
