public class TextField implements Field {
    private String label;
    private int x, y;
   

    public TextField(String label, int x, int y) {
        this.label = label;
        this.x = x;
        this.y = y;
    }

    @Override
    public Field clone() {
        return new TextField(this.label, this.x, this.y);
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
        System.out.println("TextField: " + label + " (" + x + "," + y + ")");
    }
}
