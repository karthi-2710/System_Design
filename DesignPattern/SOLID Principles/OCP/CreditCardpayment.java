public class CreditCardpayment implements PaymentMethod {
    @Override
    public void pay() {
        System.out.println("Paying with Credit Card");
    }
}