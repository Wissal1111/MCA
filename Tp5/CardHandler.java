public class CardHandler extends PaymentHandler{
    @Override
    public void handle(double amount){
        if(amount<1000){
            System.out.println("Payement done by Card");
        }else{
           super.checkNext(amount);
        }
    }
}
