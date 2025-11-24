public class DatabaseModule implements Module {
    @Override
    public void initialize() {
        Configuration config = Configuration.getInstance();
        System.out.println("Connecting to database: " + config.getDatabaseName());
    }
}
