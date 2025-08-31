import java.util.Scanner;

class Book {
    // Attributes
    private String title;
    private String author;
    private String publisher;
    private double price;

    // Method to input book details
    public void inputDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Book Title: ");
        title = sc.nextLine();

        System.out.print("Enter Author: ");
        author = sc.nextLine();

        System.out.print("Enter Publisher: ");
        publisher = sc.nextLine();

        System.out.print("Enter Price: ");
        price = sc.nextDouble();
        sc.nextLine(); // consume newline
    }

    // Method to display book information
    public void displayDetails() {
        System.out.println("\n--- Book Information ---");
        System.out.println("Title     : " + title);
        System.out.println("Author    : " + author);
        System.out.println("Publisher : " + publisher);
        System.out.println("Price     : " + price);
    }

    // Method to search book by title
    public boolean searchByTitle(String searchTitle) {
        return title.equalsIgnoreCase(searchTitle);
    }
}

public class LibraryBookManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        Book[] books = new Book[n];

        // Input details of books
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Book " + (i + 1) + ":");
            books[i] = new Book();
            books[i].inputDetails();
        }

        // Display all books
        System.out.println("\n--- All Books in Library ---");
        for (int i = 0; i < n; i++) {
            books[i].displayDetails();
        }

        // Search book by title
        System.out.print("\nEnter title to search: ");
        String searchTitle = sc.nextLine();

        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (books[i].searchByTitle(searchTitle)) {
                System.out.println("\nBook Found:");
                books[i].displayDetails();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nBook with title '" + searchTitle + "' not found!");
        }
    }
}
