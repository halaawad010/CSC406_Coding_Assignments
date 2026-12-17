
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter a string: ");
        String original = input.nextLine();


        String processedString = original.replaceAll("\\s+", "").toLowerCase();


        String reversedString = new StringBuilder(processedString).reverse().toString();


        if (processedString.equals(reversedString)) {
            System.out.println(original + " is a palindrome");
        } else {
            System.out.println(original + " is not a palindrome");
        }

        input.close(); // Close the scanner
    }
}
