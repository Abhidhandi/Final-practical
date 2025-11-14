import java.io.*;
import java.util.*;

class Employee {
    String name, designation;
    int id;
    double salary;

    Employee(String name, int id, String designation, double salary) {
        this.name = name;
        this.id = id;
        this.designation = designation;
        this.salary = salary;
    }

    public String toString() {
        return id + "," + name + "," + designation + "," + salary;
    }
}

public class Main {
    static final String FILE = "employees.txt";

    public static void addEmployee() throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Designation: ");
        String des = sc.nextLine();

        System.out.print("Enter Salary: ");
        double sal = sc.nextDouble();

        Employee e = new Employee(name, id, des, sal);

        PrintWriter pw = new PrintWriter(new FileWriter(FILE, true));
        pw.println(e);
        pw.close();

        System.out.println("Employee Added!\n");
    }

    public static void displayAll() throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            System.out.println("\n--- Employee Records ---");
            while ((line = br.readLine()) != null)
                System.out.println(line);
            System.out.println();
        } catch (FileNotFoundException e) {
            System.out.println("No employees found.\n");
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add Employee");
            System.out.println("2. Display All");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1: addEmployee(); break;
                case 2: displayAll(); break;
                case 3: System.exit(0);
                default: System.out.println("Invalid choice!\n");
            }
        }
    }
}
