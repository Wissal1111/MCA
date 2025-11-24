public class FileModule implements Module {
    @Override
    public void initialize() {
        Configuration config = Configuration.getInstance();
        System.out.println("Initializing file logging at: " + config.getLogFilePath());
    }
}
