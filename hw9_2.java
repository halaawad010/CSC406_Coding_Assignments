
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu
//line 6-86 RegularPolygon.java
//line 88-114 main.java

public class RegularPolygon {
    // Private data fields
    private int n; // Number of sides in the polygon
    private double side; // Length of each side
    private double x; // x-coordinate of the polygon’s center
    private double y; // y-coordinate of the polygon’s center

    // No-arg constructor that sets default values
    public RegularPolygon() {
        this.n = 3; // Default number of sides is 3 (triangle)
        this.side = 1; // Default length of each side is 1
        this.x = 0; // Default x-coordinate of the center is 0
        this.y = 0; // Default y-coordinate of the center is 0
    }

    // Constructor that specifies the number of sides and the length of each side
    public RegularPolygon(int n, double side) {
        this.n = n; // Set number of sides to specified value
        this.side = side; // Set length of each side to specified value
        this.x = 0; // Default x-coordinate of the center is 0
        this.y = 0; // Default y-coordinate of the center is 0
    }

    // Constructor that specifies number of sides, length of each side, and center coordinates
    public RegularPolygon(int n, double side, double x, double y) {
        this.n = n; // Set number of sides to specified value
        this.side = side; // Set length of each side to specified value
        this.x = x; // Set x-coordinate of the center to specified value
        this.y = y; // Set y-coordinate of the center to specified value
    }

    // Accessor method for number of sides
    public int getN() {
        return n; // Return the current number of sides
    }

    // Mutator method for number of sides
    public void setN(int n) {
        this.n = n; // Update the number of sides to specified value
    }

    // Accessor method for the length of each side
    public double getSide() {
        return side; // Return the current length of each side
    }

    // Mutator method for the length of each side
    public void setSide(double side) {
        this.side = side; // Update the length of each side to specified value
    }

    // Accessor method for x-coordinate of the center
    public double getX() {
        return x; // Return the current x-coordinate of the center
    }

    // Mutator method for x-coordinate of the center
    public void setX(double x) {
        this.x = x; // Update the x-coordinate of the center to specified value
    }

    // Accessor method for y-coordinate of the center
    public double getY() {
        return y; // Return the current y-coordinate of the center
    }

    // Mutator method for y-coordinate of the center
    public void setY(double y) {
        this.y = y; // Update the y-coordinate of the center to specified value
    }

    // Method to calculate and return the perimeter of the polygon
    public double getPerimeter() {
        return n * side; // Perimeter is the number of sides multiplied by the length of each side
    }

    // Method to calculate and return the area of the polygon
    public double getArea() {
        return (n * Math.pow(side, 2)) / (4 * Math.tan(Math.PI / n)); // Area formula for regular polygon
    }
}

public class main {

        // Main method to test the RegularPolygon class
    public static void main(String[] args) {
        // Display university, department, and user details
        System.out.println("Carson-Newman University");
        System.out.println("Computer Science");
        System.out.println("Name: Hala Awad");

        // Create three RegularPolygon objects with different constructors
        RegularPolygon polygon1 = new RegularPolygon(); // Default polygon (triangle)
        RegularPolygon polygon2 = new RegularPolygon(6, 4); // Hexagon with side length 4
        RegularPolygon polygon3 = new RegularPolygon(10, 4, 5.6, 7.8); // Decagon with side length 4 and specified center

        // Display perimeter and area for the first polygon
        System.out.printf("Polygon 1 perimeter: %.1f%n", polygon1.getPerimeter()); // Print perimeter of polygon 1
        System.out.printf("Polygon 1 area: %s%n", polygon1.getArea()); // Print area of polygon 1

        // Display perimeter and area for the second polygon
        System.out.printf("Polygon 2 perimeter: %.1f%n", polygon2.getPerimeter()); // Print perimeter of polygon 2
        System.out.printf("Polygon 2 area: %s%n", polygon2.getArea()); // Print area of polygon 2

        // Display perimeter and area for the third polygon
        System.out.printf("Polygon 3 perimeter: %.1f%n", polygon3.getPerimeter()); // Print perimeter of polygon 3
        System.out.printf("Polygon 3 area: %s%n", polygon3.getArea()); // Print area of polygon 3
    }
}
