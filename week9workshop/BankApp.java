package week9workshop;

public class BankApp {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount("101", "Bijendra", 5000, 5);
        savings.deposit(2000);
        System.out.println("Interest Earned: " + savings.calculateInterest());
        System.out.println("Final Balance (Savings): " + savings.getBalance());
        

        CurrentAccount current = new CurrentAccount("102", "Bijendra", 3000, 1000);
        current.deposit(1500);
        current.withdraw(3000);
        System.out.println("Final Balance (Current): " + current.getBalance());
    }
}
