
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class Swap {

    public static void swap(int num1, int num2) {
        System.out.println("Before invoking the swap method, num1 is " + num1 + " and num2 is " + num2);


        int temp = num1;
        num1 = num2;
        num2 = temp;

        System.out.println("After swapping, num1 is " + num1 + " and num2 is " + num2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("num1: ");
        int num1 = scanner.nextInt();

        System.out.print("num2: ");
        int num2 = scanner.nextInt();


        System.out.println("\nCarson-Newman University");
        System.out.println("Name: Hala Awad");
        System.out.println("ID: 0621038");
        System.out.println("Email: hhawad@cn.edu");


        swap(num1, num2);

        scanner.close();
    }
}
