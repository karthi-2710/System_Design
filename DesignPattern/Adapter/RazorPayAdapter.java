public class RazorPayAdapter implements PaymentProcessor {
    private String phoneno;
    public RazorPayAdapter(String phoneno){
        this.phoneno=phoneno;
    }
    @Override
    public void pay(double amountInUSD){
        System.out.println("Stripe Payment of : "+amountInUSD+"USD from Card Number :");
    }
    
}
