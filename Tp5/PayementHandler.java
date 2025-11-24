abstract class PaymentHandler {
    protected PaymentHandler next;

    public void setNext(PaymentHandler next) {
        this.next = next;
    }

    public abstract void handle(double amount);
    public void checkNext(double amount){
        if(next!=null){
            next.handle(amount);
        }else {
            System.out.println("Payement impossible");
        }
    }
}
