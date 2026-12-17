
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class LoanAmortizationSchedule {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter loan amount, for example 120000.95: ");
        double loanAmount = input.nextDouble();


        System.out.print("Enter number of years as an integer, for example 5: ");
        int numberOfYears = input.nextInt();


        System.out.print("Enter yearly interest rate, for example 8.25: ");
        double annualInterestRate = input.nextDouble();


        double monthlyInterestRate = annualInterestRate / 1200;


        double monthlyPayment = loanAmount * monthlyInterestRate /
                (1 - 1 / Math.pow(1 + monthlyInterestRate, numberOfYears * 12));


        double totalPayment = monthlyPayment * numberOfYears * 12;


        System.out.printf("Monthly Payment: %.2f\n", monthlyPayment);
        System.out.printf("Total Payment: %.2f\n\n", totalPayment);


        System.out.printf("%-13s%-15s%-15s%-15s\n", "Payment#", "Interest", "Principal", "Balance");


        double balance = loanAmount;


        for (int paymentNumber = 1; paymentNumber <= numberOfYears * 12; paymentNumber++) {

            double interest = monthlyInterestRate * balance;


            double principal = monthlyPayment - interest;


            balance -= principal;


            System.out.printf("%-13d%-15.2f%-15.2f%-15.2f\n", paymentNumber, interest, principal, balance);
        }
    }
}
