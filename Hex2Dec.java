
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class Hex2Dec {
    /** Main method */
    public static void main(String[] args) {
        // Create a Scanner
        Scanner input = new Scanner(System.in);

        // Prompt the user to enter a string
        System.out.print("Enter a hex number: ");
        String hex = input.nextLine();

        System.out.println("The decimal value for hex number " + hex + " is " + hexToDecimal(hex.toUpperCase()));

        input.close();
    }

    /** Convert a hex string to a decimal value */
    public static int hexToDecimal(String hex) {
        int decimalValue = 0; // Variable to store the decimal value
        // Loop through each character in the hex string
        for (int i = 0; i < hex.length(); i++) {
            char hexChar = hex.charAt(i); // Get the character at the current index
            decimalValue = decimalValue * 16 + hexCharToDecimal(hexChar); // Update decimal value
        }
        return decimalValue; // Return the computed decimal value
    }

    /** Convert a hex character to its decimal equivalent */
    public static int hexCharToDecimal(char ch) {
        if (ch >= 'A' && ch <= 'F') {
            return 10 + ch - 'A'; // Convert 'A' to 'F' to 10 to 15
        } else {
            return ch - '0'; // Convert '0' to '9' to 0 to 9
        }
    }
}
