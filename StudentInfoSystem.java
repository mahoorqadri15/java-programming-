import java.util.Scanner;

class Student {
    // Attributes
    private String rollNumber;
    private String name;
    private String course;
    private int[] marks = new int[3];
    private int total;
    private double average;

    // Method to accept student details
    public void acceptDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll Number: ");
        rollNumber = sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Course: ");
        course = sc.nextLine();

        System.out.println("Enter marks in 3 subjects: ");
        for (int i = 0; i < 3; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }
    }

    // Method to calculate total and average marks
    public void calculateResult() {
        total = 0;
        for (int i = 0; i < 3; i++) {
            total += marks[i];
        }
        average = total / 3.0;
    }

    // Method to display student information
    public void displayDetails() {
        System.out.println("\n--- Student Information ---");
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Name        : " + name);
        System.out.println("Course      : " + course);
        System.out.println("Marks       : " + marks[0] + ", " + marks[1] + ", " + marks[2]);
        System.out.println("Total Marks : " + total);
        System.out.println("Average     : " + average);
    }
}

public class StudentInfoSystem {
    public static void main(String[] args) {
        Student s = new Student();

        s.acceptDetails();     // Input student details
        s.calculateResult();   // Calculate total and average
        s.displayDetails();    // Show details
    }
}
