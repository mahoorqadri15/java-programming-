import java.util.Scanner;

class Distance {
    // Attributes
    private int feet;
    private int inches;

    // Method to accept values
    public void acceptValues() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter feet: ");
        feet = sc.nextInt();
        System.out.print("Enter inches: ");
        inches = sc.nextInt();
    }

    // Method to convert distance to meters and centimeters
    public void convertToMetric() {
        // 1 foot = 30.48 cm, 1 inch = 2.54 cm
        double totalInches = (feet * 12) + inches;
        double centimeters = totalInches * 2.54;
        double meters = centimeters / 100;

        System.out.println("\n--- Conversion ---");
        System.out.println("Distance in meters      : " + meters);
        System.out.println("Distance in centimeters : " + centimeters);
    }

    // Method to add two distances
    public static Distance addDistances(Distance d1, Distance d2) {
        Distance result = new Distance();
        result.feet = d1.feet + d2.feet;
        result.inches = d1.inches + d2.inches;

        // Convert inches to feet if >= 12
        if (result.inches >= 12) {
            result.feet += result.inches / 12;
            result.inches = result.inches % 12;
        }
        return result;
    }

    // Method to display distance
    public void display() {
        System.out.println(feet + " feet " + inches + " inches");
    }
}

public class DistanceConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // First distance
        System.out.println("Enter first distance: ");
        Distance d1 = new Distance();
        d1.acceptValues();

        // Second distance
        System.out.println("\nEnter second distance: ");
        Distance d2 = new Distance();
        d2.acceptValues();

        // Display conversions
        System.out.println("\nFirst Distance:");
        d1.display();
        d1.convertToMetric();

        System.out.println("\nSecond Distance:");
        d2.display();
        d2.convertToMetric();

        // Add two distances
        Distance sum = Distance.addDistances(d1, d2);
        System.out.println("\n--- Sum of Distances ---");
        sum.display();
    }
}
