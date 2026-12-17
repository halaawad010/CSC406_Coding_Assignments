
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class DecimalToHexadecimal {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter a decimal number: ");
        int decimal = input.nextInt();


        String hex = Integer.toHexString(decimal).toUpperCase();


        System.out.println("The hex number is " + hex);
    }
}
