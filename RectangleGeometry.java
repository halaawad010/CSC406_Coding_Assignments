
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class RectangleGeometry {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Prompt the user to enter the coordinates of the point
        System.out.print("Enter a point with two coordinates: ");
        double x = input.nextDouble();
        double y = input.nextDouble();

        // Define the width and height of the rectangle
        double rectangleWidth = 10.0;
        double rectangleHeight = 5.0;

        // Check if the point is within the rectangle
        boolean isInRectangle = (Math.abs(x) <= rectangleWidth / 2) && (Math.abs(y) <= rectangleHeight / 2);

        // Display the result
        if (isInRectangle) {
            System.out.println("Point (" + x + ", " + y + ") is in the rectangle");
        } else {
            System.out.println("Point (" + x + ", " + y + ") is not in the rectangle");
        }
    }
}
