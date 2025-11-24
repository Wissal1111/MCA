public class Main2 {
    public static void main(String[] args) {
        PaymentHandler bank=new BankHandler();
        PaymentHandler card=new CardHandler();
        PaymentHandler paypal=new PayPalHandler();


      bank.setNext(card);
      card.setNext(paypal);

      bank.handle(400);
      bank.handle(800);
      bank.handle(1200);
      bank.handle(2000);

    }
}
