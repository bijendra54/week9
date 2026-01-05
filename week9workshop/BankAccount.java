package week9workshop;

class BankAccount {
    String accountNumber;
    String accountholderName;
    double balance;

    public BankAccount(String accountNumber, String accountholderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountholderName = accountholderName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " Current Balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountholderName, double balance, double interestRate) {
        super(accountNumber, accountholderName, balance);
        this.interestRate = interestRate;
    }

    public double calculateInterest() {
        double interest = super.getBalance() * interestRate / 100;
        return interest;
    }
}

class CurrentAccount extends BankAccount {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String accountholderName, double balance, double overdraftLimit) {
        super(accountNumber, accountholderName, balance);
        this.overdraftLimit = overdraftLimit;
    }

     public void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + "  Current Balance: " + balance);
        } else {
            System.out.println("Withdrawal denied! Amount exceeds overdraft limit.");
        }
    }
}


    

