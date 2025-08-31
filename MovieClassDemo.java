import java.util.Scanner;

class Movie {
    // Attributes
    private String name;
    private String director;
    private int releaseYear;
    private double rating;

    // Method to input movie details
    public void inputDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Movie Name: ");
        name = sc.nextLine();

        System.out.print("Enter Director: ");
        director = sc.nextLine();

        System.out.print("Enter Release Year: ");
        releaseYear = sc.nextInt();

        System.out.print("Enter Rating (0.0 - 10.0): ");
        rating = sc.nextDouble();
        sc.nextLine(); // consume newline
    }

    // Method to display movie information
    public void displayDetails() {
        System.out.println("\n--- Movie Information ---");
        System.out.println("Name         : " + name);
        System.out.println("Director     : " + director);
        System.out.println("Release Year : " + releaseYear);
        System.out.println("Rating       : " + rating);
    }

    // Method to check rating threshold
    public boolean hasHighRating(double threshold) {
        return rating > threshold;
    }
}

public class MovieClassDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of movies: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        Movie[] movies = new Movie[n];

        // Input movies
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Movie " + (i + 1) + ":");
            movies[i] = new Movie();
            movies[i].inputDetails();
        }

        // Display all movies
        System.out.println("\n--- All Movies ---");
        for (Movie movie : movies) {
            movie.displayDetails();
        }

        // Show movies with rating above threshold
        System.out.print("\nEnter rating threshold: ");
        double threshold = sc.nextDouble();

        System.out.println("\n--- Movies with Rating above " + threshold + " ---");
        boolean found = false;
        for (Movie movie : movies) {
            if (movie.hasHighRating(threshold)) {
                movie.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No movies found above this rating!");
        }
    }
}
