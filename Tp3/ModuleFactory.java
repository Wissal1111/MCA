public class ModuleFactory {
    public static Module createModule(String type) {
        switch (type.toLowerCase()) {
            case "database":
                return new DatabaseModule();
            case "file":
                return new FileModule();
            case "network":
                return new NetworkModule();
            default:
                throw new IllegalArgumentException("Unknown module type: " + type);
        }
    }
}
