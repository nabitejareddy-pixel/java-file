 public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;

    // Constructor 1
    public BankAccount(String accountNumber, String accountHolderName, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.accountType = accountType;
        this.balance = 0.0;
    }

    // Constructor 2 (overloaded)
    public BankAccount(String accountNumber, String accountHolderName,
                       String accountType, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.accountType = accountType;

        if (initialDeposit > 0) {
            this.balance = initialDeposit;
        } else {
            this.balance = 0.0;
        }
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
        } else {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    // Get balance
    public double getBalance() {
        return balance;
    }

    // Display account information
    public void displayAccountInfo() {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolderName);
        System.out.println("Account Type   : " + accountType);
        System.out.println("Balance        : " + balance);
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {

        // Using Constructor 1
        BankAccount acc1 = new BankAccount("101", "Ram", "SAVINGS");

        // Using Constructor 2
        BankAccount acc2 = new BankAccount("102", "Rahul", "CURRENT", 5000);

        // Operations on Account 1
        acc1.deposit(2000);
        acc1.withdraw(500);

        // Operations on Account 2
        acc2.deposit(1000);
        acc2.withdraw(3000);

        // Display details
        acc1.displayAccountInfo();
        acc2.displayAccountInfo();

        // Display balances
        System.out.println("Account 1 Balance: " + acc1.getBalance());
        System.out.println("Account 2 Balance: " + acc2.getBalance());
    }
}
