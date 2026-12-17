
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu
//line 6-60 QuadraticEquation.java
//line 62-94 main.java

import java.util.Scanner; // Import Scanner for user input

public class QuadraticEquation {
    // Private data fields for the coefficients of the quadratic equation
    private double a; // Coefficient a
    private double b; // Coefficient b
    private double c; // Coefficient c

    // Constructor to initialize the coefficients a, b, and c
    public QuadraticEquation(double a, double b, double c) {
        this.a = a; // Set coefficient a to specified value
        this.b = b; // Set coefficient b to specified value
        this.c = c; // Set coefficient c to specified value
    }

    // Getter method for coefficient a
    public double getA() {
        return a; // Return the value of a
    }

    // Getter method for coefficient b
    public double getB() {
        return b; // Return the value of b
    }

    // Getter method for coefficient c
    public double getC() {
        return c; // Return the value of c
    }

    // Method to calculate and return the discriminant of the equation
    public double getDiscriminant() {
        return (b * b) - (4 * a * c); // Formula for discriminant: b^2 - 4ac
    }

    // Method to calculate and return the first root if the discriminant is non-negative
    public double getRoot1() {
        double discriminant = getDiscriminant(); // Get the discriminant value
        if (discriminant >= 0) { // Check if the discriminant is non-negative
            return (-b + Math.sqrt(discriminant)) / (2 * a); // Calculate root using positive square root
        } else {
            return 0; // Return 0 if the discriminant is negative (no real roots)
        }
    }

    // Method to calculate and return the second root if the discriminant is non-negative
    public double getRoot2() {
        double discriminant = getDiscriminant(); // Get the discriminant value
        if (discriminant >= 0) { // Check if the discriminant is non-negative
            return (-b - Math.sqrt(discriminant)) / (2 * a); // Calculate root using negative square root
        } else {
            return 0; // Return 0 if the discriminant is negative (no real roots)
        }
    }
}

import java.util.Scanner;
public class main {

    // Main method to test the QuadraticEquation class
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Prompt the user to enter values for a, b, and c
        System.out.print("Enter a, b, c: ");
        double a = input.nextDouble(); // Read coefficient a
        double b = input.nextDouble(); // Read coefficient b
        double c = input.nextDouble(); // Read coefficient c

        // Create a QuadraticEquation object with the specified coefficients
        QuadraticEquation equation = new QuadraticEquation(a, b, c);

        // Get the discriminant of the equation
        double discriminant = equation.getDiscriminant();

        // Determine the number of roots based on the discriminant
        if (discriminant > 0) { // If discriminant is positive, there are two roots
            System.out.println("The roots are " + equation.getRoot1() + " and " + equation.getRoot2());
        } else if (discriminant == 0) { // If discriminant is 0, there is one root
            System.out.println("The root is " + equation.getRoot1());
        } else { // If discriminant is negative, there are no real roots
            System.out.println("The equation has no roots");
        }

        // Close the Scanner object
        input.close();
    }
}
