
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class CountNumbersAndComputeAverage {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        int countPositive = 0;
        int countNegative = 0;
        int total = 0;
        int count = 0;


        System.out.print("Enter an integer, the input ends if it is 0: ");

        while (true) {
            int number = input.nextInt();


            if (number == 0) {
                break;
            }


            if (number > 0) {
                countPositive++;
            } else {
                countNegative++;
            }


            total += number;
            count++;
        }


        if (count == 0) {
            System.out.println("No numbers were entered except 0.");
        } else {

            double average = (double) total / count;


            System.out.println("The number of positives is " + countPositive);
            System.out.println("The number of negatives is " + countNegative);
            System.out.println("The total is " + total);
            System.out.printf("The average is %.2f\n", average);
        }
    }
}
