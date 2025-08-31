import java.util.Scanner;

class Circle {
    // Attribute
    private double radius;

    // Method to accept radius
    public void acceptRadius() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius of the circle: ");
        radius = sc.nextDouble();
    }

    // Method to calculate area
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    // Method to calculate circumference
    public double calculateCircumference() {
        return 2 * Math.PI * radius;
    }

    // Method to display results
    public void display() {
        System.out.println("\n--- Circle Details ---");
        System.out.println("Radius        : " + radius);
        System.out.println("Area          : " + calculateArea());
        System.out.println("Circumference : " + calculateCircumference());
    }
}

public class CircleClass {
    public static void main(String[] args) {
        Circle c = new Circle();

        c.acceptRadius();  // Input radius
        c.display();       // Show area and circumference
    }
}
