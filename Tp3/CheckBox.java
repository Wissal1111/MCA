public class CheckBox implements Field {
    private String label;
    private int x, y;
    private boolean checked;

    public CheckBox(String label, int x, int y, boolean checked) {
        this.label = label;
        this.x = x;
        this.y = y;
        this.checked = checked;
    }

    @Override
    public Field clone() {
        return new CheckBox(this.label, this.x, this.y, this.checked);
    }

    @Override
    public void setLabel(String label) {
        this.label = label;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void display() {
        System.out.println("CheckBox: " + label + " (" + x + "," + y + "), checked=" + checked);
    }
}
