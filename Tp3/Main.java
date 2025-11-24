import java.util.List;

public class Main {
    public static void main(String[] args) {
        PrototypeManager manager = new PrototypeManager();

        // Register base prototypes
        manager.registerPrototype("text", new TextField("Default Text", 0, 0));
        manager.registerPrototype("checkbox", new CheckBox("Default Check", 0, 0, false));
        manager.registerPrototype("dropdown", new DropDown("Default List", List.of("A", "B", "C")));

        // Clone and customize
        TextField nameField = (TextField) manager.createClone("text");
        nameField.setLabel("Name");
        nameField.setPosition(10, 20);

        CheckBox acceptTerms = (CheckBox) manager.createClone("checkbox");
        acceptTerms.setLabel("Accept Terms?");
        acceptTerms.setPosition(15, 40);

        DropDown country = (DropDown) manager.createClone("dropdown");
        country.setLabel("Country");
      

        // Display
        nameField.display();
        acceptTerms.display();
        country.display();
    }
}
