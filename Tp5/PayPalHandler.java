class PayPalHandler extends PaymentHandler {
    @Override
    public void handle(double amount) {
        if (amount <= 1500) {
            System.out.println("Payment done by PayPal");
        } else {
           super.checkNext(amount);
        }
    }
}