
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class HexToBinary {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter a hex digit: ");
        char hex = input.nextLine().charAt(0);


        hex = Character.toUpperCase(hex);


        if (hex >= '0' && hex <= '9') {

            int decimal = hex - '0';
            System.out.println("The binary value is " + Integer.toBinaryString(decimal));
        } else if (hex >= 'A' && hex <= 'F') {

            int decimal = hex - 'A' + 10;
            System.out.println("The binary value is " + Integer.toBinaryString(decimal));
        } else {

            System.out.println(hex + " is an invalid input");
        }
    }
}

