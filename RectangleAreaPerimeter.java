import java.util.Scanner;

class Rectangle {
    // Attributes
    private double length;
    private double width;

    // Method to accept dimensions
    public void acceptDimensions() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Length: ");
        length = sc.nextDouble();

        System.out.print("Enter Width: ");
        width = sc.nextDouble();
    }

    // Method to calculate area
    public double calculateArea() {
        return length * width;
    }

    // Method to calculate perimeter
    public double calculatePerimeter() {
        return 2 * (length + width);
    }

    // Method to display results
    public void display() {
        System.out.println("\n--- Rectangle Details ---");
        System.out.println("Length     : " + length);
        System.out.println("Width      : " + width);
        System.out.println("Area       : " + calculateArea());
        System.out.println("Perimeter  : " + calculatePerimeter());
    }
}

public class RectangleAreaPerimeter {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();

        rect.acceptDimensions();  // Input length & width
        rect.display();           // Show results
    }
}
