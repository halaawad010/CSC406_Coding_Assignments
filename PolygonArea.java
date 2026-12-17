
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;
import java.lang.Math;

public class PolygonArea {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter the number of sides: ");
        int n = input.nextInt();


        System.out.print("Enter the side: ");
        double s = input.nextDouble();


        double area = (n * Math.pow(s, 2)) / (4 * Math.tan(Math.PI / n));


        System.out.println("The area of the polygon is " + area);
    }
}
