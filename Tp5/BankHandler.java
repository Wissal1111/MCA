class BankHandler extends PaymentHandler {
    @Override
    public void handle(double amount) {
        if (amount <= 500) {
            System.out.println("Payment done by Bank");
        } else {
            super.checkNext(amount);
        }
    }
}