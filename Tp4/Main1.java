
public class Main1 {
    public static void main(String[] args) {
        AwsFacade awsFacade = new AwsFacade();

        awsFacade.deployApplication("app.zip", "i-0abcd1234efgh5678");
        awsFacade.saveData("UserID", "12345");
    }
}