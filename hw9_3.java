
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu
//line 6-73 Circle2D.java
//line 75-97 main.java

public class Circle2D {
    // Private data fields
    private double x; // x-coordinate of the center of the circle
    private double y; // y-coordinate of the center of the circle
    private double radius; // Radius of the circle

    // No-arg constructor that sets default values
    public Circle2D() {
        this.x = 0; // Default x-coordinate is 0
        this.y = 0; // Default y-coordinate is 0
        this.radius = 1; // Default radius is 1
    }

    // Constructor that sets specific values for x, y, and radius
    public Circle2D(double x, double y, double radius) {
        this.x = x; // Set x-coordinate to specified value
        this.y = y; // Set y-coordinate to specified value
        this.radius = radius; // Set radius to specified value
    }

    // Accessor method for x-coordinate
    public double getX() {
        return x; // Return the x-coordinate of the circle's center
    }

    // Accessor method for y-coordinate
    public double getY() {
        return y; // Return the y-coordinate of the circle's center
    }

    // Accessor method for radius
    public double getRadius() {
        return radius; // Return the radius of the circle
    }

    // Method to calculate and return the area of the circle
    public double getArea() {
        return Math.PI * radius * radius; // Area formula for a circle: π * r^2
    }

    // Method to calculate and return the perimeter of the circle
    public double getPerimeter() {
        return 2 * Math.PI * radius; // Perimeter formula for a circle: 2 * π * r
    }

    // Method to check if a point (px, py) is inside the circle
    public boolean contains(double px, double py) {
        // Calculate the distance between the center (x, y) and the point (px, py)
        double distance = Math.sqrt(Math.pow(px - x, 2) + Math.pow(py - y, 2));
        return distance < radius; // Return true if distance is less than radius (inside circle)
    }

    // Method to check if another circle is entirely within this circle
    public boolean contains(Circle2D circle) {
        // Calculate the distance between the centers of this circle and the specified circle
        double distance = Math.sqrt(Math.pow(circle.getX() - x, 2) + Math.pow(circle.getY() - y, 2));
        // Return true if the distance plus the radius of the specified circle is within this circle's radius
        return distance + circle.getRadius() <= radius;
    }

    // Method to check if another circle overlaps with this circle
    public boolean overlaps(Circle2D circle) {
        // Calculate the distance between the centers of this circle and the specified circle
        double distance = Math.sqrt(Math.pow(circle.getX() - x, 2) + Math.pow(circle.getY() - y, 2));
        // Return true if the distance is less than the sum of both radii (overlapping)
        return distance < (radius + circle.getRadius());
    }
}

public class main {

        // Main method to test the Circle2D class
    public static void main(String[] args) {
        // Create Circle2D object c1 with specified values
        Circle2D c1 = new Circle2D(2, 2, 5.5); // Circle with center at (2, 2) and radius 5.5

        // Display the area of c1
        System.out.println("Area is " + c1.getArea()); // Print area of c1

        // Display the perimeter of c1
        System.out.println("Perimeter is " + c1.getPerimeter()); // Print perimeter of c1

        // Check if c1 contains the point (3, 3)
        System.out.println("c1 contains point (3, 3)? " + c1.contains(3, 3)); // Print true or false based on containment

        // Check if c1 contains another circle with center (4, 5) and radius 10.5
        System.out.println("c1 contains circle Circle2D(4, 5, 10.5)? " + c1.contains(new Circle2D(4, 5, 10.5))); // Print result

        // Check if c1 overlaps with another circle with center (3, 5) and radius 2.3
        System.out.println("c1 overlaps circle Circle2D(3, 5, 2.3)? " + c1.overlaps(new Circle2D(3, 5, 2.3))); // Print result
    }
}
