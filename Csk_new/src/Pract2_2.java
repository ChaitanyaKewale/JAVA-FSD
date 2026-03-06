import java.util.Scanner;

public class Pract2_2 {


    private String accountHolderName;
    private long accountNumber;
    private double balance;

    public Pract2_2(String accountHolderName, long accountNumber, double initialBalance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        System.out.println("Account created successfully for " + this.accountHolderName);
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
            System.out.println("Current Balance: $" + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);
            System.out.println("Current Balance: $" + balance);
        } else if (amount > balance) {
            System.out.println("Insufficient funds for withdrawal.");
        } else {
            System.out.println("Withdrawal amount must be positive.");
        }
    }
    public void displayDetails() {
        System.out.println("\n Account Details \n");
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: $" + balance);
    }

    public static void main(String[] args) {

        Pract2_2 myAccount = new Pract2_2("John Doe", 123456789L, 1000.00);
        myAccount.displayDetails();
        myAccount.deposit(500.00);
        myAccount.withdraw(200.00);
        myAccount.withdraw(2000.00);
        myAccount.displayDetails();

    }
}
