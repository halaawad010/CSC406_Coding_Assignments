
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class SwapArray {

    public static int[] swapFirstAndLast(int[] array) {
        int[] newArray = array.clone();


        int temp = newArray[0];
        newArray[0] = newArray[newArray.length - 1];
        newArray[newArray.length - 1] = temp;

        return newArray;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Carson-Newman University");
        System.out.println("Name: Hala Awad");
        System.out.println("ID: 0621038");
        System.out.println("Email: hhawad@cn.edu");


        System.out.print("\nOriginal array: ");
        String input = scanner.nextLine();
        String[] inputArray = input.split(" ");

        int[] array = new int[inputArray.length];


        for (int i = 0; i < inputArray.length; i++) {
            array[i] = Integer.parseInt(inputArray[i]);
        }


        int[] swappedArray = swapFirstAndLast(array);


        System.out.print("Result array: ");
        for (int num : swappedArray) {
            System.out.print(num + " ");
        }

        scanner.close();
    }
}
