
public class DCPayment implements PaymentStrategy {
    private String cardNumber;
    private String cvv;
    private String expiryDate;

    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Debit Card ending with " + cardNumber.substring(cardNumber.length() - 4));
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCvv() {
        return cvv;
    }

    public String getExpiryDate() {
        return expiryDate;
    }
}