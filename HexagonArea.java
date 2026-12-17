
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;
import java.lang.Math;

public class HexagonArea {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter the side: ");
        double side = input.nextDouble();


        double area = (6 * Math.pow(side, 2)) / (4 * Math.tan(Math.PI / 6));


        area = Math.round(area * 100.0) / 100.0;


        System.out.println("The area of the hexagon is " + area);
    }
}
