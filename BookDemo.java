// File name must be BookDemo.java
import java.util.*;

class Book {
    String title;
    String author;
    double price;

    // Constructor 1: No parameters (default book)
    Book() {
        this.title = "Unknown Title";
        this.author = "Unknown Author";
        this.price = 0.0;
    }

    // Constructor 2: Title and Author
    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.price = 0.0; // default price
    }

    // Constructor 3: Title, Author, and Price
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Method to display book info
    void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("--------------------");
    }
}

public class BookDemo {
    public static void main(String[] args) {
        // Creating objects using different constructors
        Book book1 = new Book();
        Book book2 = new Book("The Alchemist", "Paulo Coelho");
        Book book3 = new Book("Java Programming", "Herbert Schildt", 550.50);

        // Display information
        book1.displayInfo();
        book2.displayInfo();
        book3.displayInfo();
    }
}
