public class Main {
    public static void main(String[] args) {
        PaymentService paymentService=new PaymentService();
        paymentService.processpayment(new CreditCardpayment());
    }
}
