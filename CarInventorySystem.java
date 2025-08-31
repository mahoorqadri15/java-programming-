import java.util.Scanner;

class Car {
    // Attributes
    private String model;
    private int year;
    private double price;

    // Method to input car details
    public void inputDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Car Model: ");
        model = sc.nextLine();

        System.out.print("Enter Year: ");
        year = sc.nextInt();

        System.out.print("Enter Price: ");
        price = sc.nextDouble();
        sc.nextLine(); // consume newline
    }

    // Method to display car details
    public void displayDetails() {
        System.out.println("\n--- Car Details ---");
        System.out.println("Model : " + model);
        System.out.println("Year  : " + year);
        System.out.println("Price : " + price);
    }

    // Method to check if price is above threshold
    public boolean isPriceAbove(double amount) {
        return price > amount;
    }
}

public class CarInventorySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of cars: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        Car[] cars = new Car[n];

        // Input details of cars
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Car " + (i + 1) + ":");
            cars[i] = new Car();
            cars[i].inputDetails();
        }

        // Ask threshold
        System.out.print("\nEnter price threshold: ");
        double threshold = sc.nextDouble();

        // Display cars with price above threshold
        System.out.println("\n--- Cars with Price above " + threshold + " ---");
        boolean found = false;
        for (Car car : cars) {
            if (car.isPriceAbove(threshold)) {
                car.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No cars found above this price!");
        }
    }
}
