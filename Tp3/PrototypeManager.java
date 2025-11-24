import java.util.HashMap;
import java.util.Map;

public class PrototypeManager {
    private Map<String, Field> prototypes = new HashMap<>();

    public void registerPrototype(String key, Field prototype) {
        prototypes.put(key, prototype);
    }

    public Field createClone(String key) {
        Field prototype = prototypes.get(key);
        if (prototype != null) {
            return prototype.clone();
        }
        System.out.println("Prototype not found: " + key);
        return null;
    }
}
