
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class StandardDeviation {


    public static double mean(double[] x) {
        double sum = 0;
        for (double num : x) {
            sum += num;
        }
        return sum / x.length;
    }


    public static double deviation(double[] x) {
        double mean = mean(x);
        double sum = 0;
        for (double num : x) {
            sum += Math.pow(num - mean, 2);
        }
        return Math.sqrt(sum / (x.length - 1));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        System.out.println("Name: Hala Awad");
        System.out.println("ID: 0621038");
        System.out.println("Email: hhawad@cn.edu");


        System.out.print("Enter ten numbers: ");
        double[] numbers = new double[10];
        for (int i = 0; i < 10; i++) {
            numbers[i] = input.nextDouble();
        }


        double mean = mean(numbers);
        double stdDev = deviation(numbers);


        System.out.printf("The mean is %.2f\n", mean);
        System.out.printf("The standard deviation is %.5f\n", stdDev);
    }
}
