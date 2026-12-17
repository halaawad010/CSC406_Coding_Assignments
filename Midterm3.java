
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class CirclePoints {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a point with two coordinates (x y): ");
        double x = input.nextDouble();
        double y = input.nextDouble();

        double distance = Math.sqrt(x * x + y * y);

        if (distance <= 10) {
            System.out.printf("Point (%.1f, %.1f) is in the circle%n", x, y);
        } else {
            System.out.printf("Point (%.1f, %.1f) is not in the circle%n", x, y);
        }

        input.close();
    }
}
