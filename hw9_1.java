
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu
//line 5-85 account.java
//line 87-109 main.java

import java.util.Date; // Import Date class for handling the date the account was created

public class Account {
    // Private data fields
    private int id; // Stores the account ID
    private double balance; // Stores the account balance
    private static double annualInterestRate; // Stores the annual interest rate (shared among all accounts)
    private Date dateCreated; // Stores the date when the account was created

    // No-arg constructor that sets default values for id and balance
    public Account() {
        this(0, 0); // Calls the other constructor with id = 0 and balance = 0
    }

    // Constructor with parameters for id and initial balance
    public Account(int id, double balance) {
        this.id = id; // Set account ID to specified value
        this.balance = balance; // Set account balance to specified value
        this.dateCreated = new Date(); // Set dateCreated to the current date and time
    }

    // Accessor method to get the account ID
    public int getId() {
        return id; // Return the current account ID
    }

    // Mutator method to set the account ID
    public void setId(int id) {
        this.id = id; // Update the account ID to the specified value
    }

    // Accessor method to get the account balance
    public double getBalance() {
        return balance; // Return the current account balance
    }

    // Mutator method to set the account balance
    public void setBalance(double balance) {
        this.balance = balance; // Update the account balance to the specified value
    }

    // Accessor method to get the annual interest rate
    public static double getAnnualInterestRate() {
        return annualInterestRate; // Return the current annual interest rate
    }

    // Mutator method to set the annual interest rate
    public static void setAnnualInterestRate(double rate) {
        annualInterestRate = rate; // Update the annual interest rate to the specified value
    }

    // Accessor method to get the date when the account was created
    public Date getDateCreated() {
        return dateCreated; // Return the date the account was created
    }

    // Method to calculate and return the monthly interest rate
    public double getMonthlyInterestRate() {
        return annualInterestRate / 12; // Divide annual interest rate by 12 to get monthly rate
    }

    // Method to calculate and return the monthly interest amount
    public double getMonthlyInterest() {
        return balance * getMonthlyInterestRate() / 100; // Multiply balance by monthly interest rate and divide by 100
    }

    // Method to withdraw a specified amount from the account
    public void withdraw(double amount) {
        if (amount <= balance) { // Check if sufficient balance is available for withdrawal
            balance -= amount; // Deduct the amount from the balance if sufficient
        } else {
            System.out.println("Insufficient balance"); // Print message if balance is insufficient
        }
    }

    // Method to deposit a specified amount to the account
    public void deposit(double amount) {
        balance += amount; // Add the amount to the current balance
    }
}

public class main {

        public static void main(String[] args) {
        // Create an Account object with ID 1122, balance $20,000, and annual interest rate 4.5%
        Account account = new Account(1122, 20000); // Initialize account with given ID and balance
        account.setAnnualInterestRate(4.5); // Set the annual interest rate for all accounts

        // Withdraw $2,500 from the account
        account.withdraw(2500); // Deduct $2,500 from the account balance

        // Deposit $3,000 to the account
        account.deposit(3000); // Add $3,000 to the account balance

        // Print account balance
        System.out.printf("Balance is %.1f%n", account.getBalance()); // Display balance in specific format

        // Print the monthly interest earned
        System.out.printf("Monthly interest is %.3f%n", account.getMonthlyInterest()); // Display monthly interest

        // Print the date the account was created
        System.out.println("This account was created at " + account.getDateCreated()); // Display creation date
    }
}

