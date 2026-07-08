package OCP2;

public class CurrentAccount implements AccountType{
    public double calculateInterest(double balance) {
        return balance * 0.03;
    }
}
