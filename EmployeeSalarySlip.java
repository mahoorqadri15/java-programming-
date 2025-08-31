import java.util.Scanner;

class Employee {
    // Attributes
    private String empID;
    private String name;
    private double basicSalary;
    private double hra, da, grossSalary;

    // Method to accept employee details
    public void acceptDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        empID = sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        basicSalary = sc.nextDouble();
    }

    // Method to calculate HRA, DA, and Gross Salary
    public void calculateSalary() {
        hra = 0.2 * basicSalary;  // 20% of basic
        da = 0.1 * basicSalary;   // 10% of basic
        grossSalary = basicSalary + hra + da;
    }

    // Method to print Salary Slip
    public void printSalarySlip() {
        System.out.println("\n--- Salary Slip ---");
        System.out.println("Employee ID   : " + empID);
        System.out.println("Name          : " + name);
        System.out.println("Basic Salary  : " + basicSalary);
        System.out.println("HRA (20%)     : " + hra);
        System.out.println("DA (10%)      : " + da);
        System.out.println("------------------------");
        System.out.println("Gross Salary  : " + grossSalary);
    }
}

public class EmployeeSalarySlip {
    public static void main(String[] args) {
        Employee emp = new Employee();

        emp.acceptDetails();     // Input details
        emp.calculateSalary();   // Compute salary
        emp.printSalarySlip();   // Display slip
    }
}
