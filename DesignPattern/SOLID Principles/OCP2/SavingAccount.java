package OCP2;

public class SavingAccount implements AccountType{
    public double calculateInterest(double balance) {
        return balance * 0.05;
    }
    
}