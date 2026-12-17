
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class ClosestPair {


    public static double calculateDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        System.out.print("Enter the number of points: ");
        int n = input.nextInt();


        double[] xPoints = new double[n];
        double[] yPoints = new double[n];


        System.out.println("Enter " + n + " points:");
        for (int i = 0; i < n; i++) {
            xPoints[i] = input.nextDouble();
            yPoints[i] = input.nextDouble();
        }


        double minDistance = Double.MAX_VALUE;
        double[] closestPoint1 = new double[2];
        double[] closestPoint2 = new double[2];


        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                double distance = calculateDistance(xPoints[i], yPoints[i], xPoints[j], yPoints[j]);
                if (distance < minDistance) {
                    minDistance = distance;
                    closestPoint1[0] = xPoints[i];
                    closestPoint1[1] = yPoints[i];
                    closestPoint2[0] = xPoints[j];
                    closestPoint2[1] = yPoints[j];
                }
            }
        }


        System.out.printf("The closest two points are (%.1f, %.1f) and (%.1f, %.1f)\n",
                          closestPoint1[0], closestPoint1[1],
                          closestPoint2[0], closestPoint2[1]);

        input.close();
    }
}
