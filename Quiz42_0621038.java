
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class EliminateDuplicates {

    public static void main(String[] args) {


        System.out.println("Name: Hala Awad");
        System.out.println("ID: 0621038");
        System.out.println("Email: hhawad@cn.edu");


        Scanner input = new Scanner(System.in);


        System.out.print("Enter ten integers: ");
        int[] list = new int[10];


        for (int i = 0; i < list.length; i++) {
            list[i] = input.nextInt();
        }


        int[] distinctList = eliminateDuplicates(list);


        System.out.println("The number of distinct integers is " + distinctList.length);


        System.out.print("The distinct integers are ");
        for (int num : distinctList) {
            System.out.print(num + " ");
        }
    }


    public static int[] eliminateDuplicates(int[] list) {

        int[] temp = new int[list.length];
        int size = 0;


        for (int i = 0; i < list.length; i++) {
            boolean isDuplicate = false;
            for (int j = 0; j < size; j++) {
                if (list[i] == temp[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                temp[size] = list[i];
                size++;
            }
        }


        int[] distinctList = new int[size];
        System.arraycopy(temp, 0, distinctList, 0, size);

        return distinctList;
    }
}
