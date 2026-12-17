
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class EliminateDuplicates {


    public static int[] eliminateDuplicates(int[] list) {

        int[] tempArray = new int[list.length];
        int count = 0;


        for (int i = 0; i < list.length; i++) {
            boolean isDuplicate = false;


            for (int j = 0; j < count; j++) {
                if (list[i] == tempArray[j]) {
                    isDuplicate = true;
                    break;
                }
            }


            if (!isDuplicate) {
                tempArray[count] = list[i];
                count++;
            }
        }


        int[] distinctArray = new int[count];
        for (int i = 0; i < count; i++) {
            distinctArray[i] = tempArray[i];
        }

        return distinctArray;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter ten integers: ");


        int[] numbers = new int[10];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
        }


        int[] distinctNumbers = eliminateDuplicates(numbers);


        System.out.println("The number of distinct integers is " + distinctNumbers.length);
        System.out.print("The distinct integers are ");
        for (int num : distinctNumbers) {
            System.out.print(num + " ");
        }

        input.close();
    }
}
