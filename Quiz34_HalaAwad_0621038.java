
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;
import java.util.Random;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();


        System.out.println("Name: Hala Awad");
        System.out.println("ID: 0621038");
        System.out.println("Email: hhawad@cn.edu");

        System.out.println("\nMath subtraction learning");

        int correctCount = 0;
        String[] results = new String[5];
        long startTime = System.currentTimeMillis();


        for (int i = 0; i < 5; i++) {

            int number1 = random.nextInt(10);
            int number2 = random.nextInt(10);


            if (number1 < number2) {
                int temp = number1;
                number1 = number2;
                number2 = temp;
            }


            System.out.print("What is " + number1 + " - " + number2 + "? ");
            int studentAnswer = scanner.nextInt();


            int correctAnswer = number1 - number2;


            if (studentAnswer == correctAnswer) {
                System.out.println("You are correct!");
                results[i] = number1 + "-" + number2 + "=" + studentAnswer + " correct";
                correctCount++;
            } else {
                System.out.println("Your answer is wrong.");
                System.out.println(number1 + " - " + number2 + " should be " + correctAnswer);
                results[i] = number1 + "-" + number2 + "=" + studentAnswer + " wrong";
            }
        }

        long endTime = System.currentTimeMillis();
        long testTime = (endTime - startTime) / 1000;


        System.out.println("\nCorrect count is " + correctCount);
        System.out.println("Test time is " + testTime + " seconds");


        for (String result : results) {
            System.out.println(result);
        }

        scanner.close();
    }
}

