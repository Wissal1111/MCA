public class Configuration {
    private static Configuration instance;  // the single instance

    private String databaseName;
    private String logFilePath;
    private String language;
    private boolean debugMode;

    // Private constructor to prevent direct instantiation
    private Configuration() {
        // Default values
        this.databaseName = "app_db";
        this.logFilePath = "/var/logs/app.log";
        this.language = "EN";
        this.debugMode = false;
    }

    // Static method to get the unique instance
    public static Configuration getInstance() {
        if (instance == null) {
            instance = new Configuration();
        }
        return instance;
    }

    // Getters and setters
    public String getDatabaseName() { return databaseName; }
    public void setDatabaseName(String databaseName) { this.databaseName = databaseName; }

    public String getLogFilePath() { return logFilePath; }
    public void setLogFilePath(String logFilePath) { this.logFilePath = logFilePath; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public boolean isDebugMode() { return debugMode; }
    public void setDebugMode(boolean debugMode) { this.debugMode = debugMode; }
}
