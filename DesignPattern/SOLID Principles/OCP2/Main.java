package OCP2;

public class Main {
    public static void main(String[] args) {  
        System.out.println("Calculated Interest of Saving Account: " + new SavingAccount().calculateInterest(1000));
        System.out.println("Calculated Interest of Current Account: " + new CurrentAccount().calculateInterest(1000));
    
    }
    }