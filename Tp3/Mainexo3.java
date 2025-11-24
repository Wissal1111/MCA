public class Mainexo3 {
    public static void main(String[] args) {
        // Access global configuration
        Configuration config = Configuration.getInstance();
        config.setDatabaseName("MyBusinessDB");
        config.setLogFilePath("/logs/system.log");
        config.setLanguage("FR");
        config.setDebugMode(true);

        // Create modules using factory
        Module dbModule = ModuleFactory.createModule("database");
        Module fileModule = ModuleFactory.createModule("file");
        Module netModule = ModuleFactory.createModule("network");

        // Initialize all
        dbModule.initialize();
        fileModule.initialize();
        netModule.initialize();

        // Change configuration globally (all modules share it)
        config.setDebugMode(false);
        System.out.println("Debug mode changed to: " + config.isDebugMode());
    }
}
