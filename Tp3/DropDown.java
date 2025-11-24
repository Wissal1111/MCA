import java.util.ArrayList;
import java.util.List;

public class DropDown implements Field {
    private String label;
    private List<String> options;

    public DropDown(String label,List<String> options) {
        this.label = label;
        this.options = options;
    }

    @Override
    public Field clone() {
        // Deep copy of list to avoid shared references
        return new DropDown(this.label, new ArrayList<>(this.options));
    }

    @Override
    public void setLabel(String label) {
        this.label = label;
    }

    @Override
    public void display() {
        System.out.println("Dropdown: " + label + ", options=" + options);
    }
}
