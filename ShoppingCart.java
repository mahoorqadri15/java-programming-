import java.util.Scanner;

class Item {
    // Attributes
    private String itemCode;
    private String name;
    private int quantity;
    private double pricePerUnit;
    private double totalPrice;

    // Method to input item details
    public void inputDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Item Code: ");
        itemCode = sc.nextLine();

        System.out.print("Enter Item Name: ");
        name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        quantity = sc.nextInt();

        System.out.print("Enter Price per Unit: ");
        pricePerUnit = sc.nextDouble();
    }

    // Method to calculate total price
    public void calculateTotalPrice() {
        totalPrice = quantity * pricePerUnit;
    }

    // Method to display item bill
    public void displayBill() {
        System.out.println("\n--- Item Bill ---");
        System.out.println("Item Code      : " + itemCode);
        System.out.println("Item Name      : " + name);
        System.out.println("Quantity       : " + quantity);
        System.out.println("Price per Unit : " + pricePerUnit);
        System.out.println("Total Price    : " + totalPrice);
    }
}

public class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        Item[] items = new Item[n];

        // Input details of items
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Item " + (i + 1) + ":");
            items[i] = new Item();
            items[i].inputDetails();
            items[i].calculateTotalPrice();
        }

        // Display bills
        System.out.println("\n===== Shopping Cart Bill =====");
        double grandTotal = 0;
        for (int i = 0; i < n; i++) {
            items[i].displayBill();
            grandTotal += (items[i].quantity * items[i].pricePerUnit);
        }

        System.out.println("\nGrand Total = " + grandTotal);
    }
}
