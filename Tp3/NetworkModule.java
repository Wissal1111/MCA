public class NetworkModule implements Module {
    @Override
    public void initialize() {
        Configuration config = Configuration.getInstance();
        System.out.println("Starting network module (debug: " + config.isDebugMode() + ")");
    }
}
