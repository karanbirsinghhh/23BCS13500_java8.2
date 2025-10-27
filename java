import java.sql.*;
import java.util.Scanner;

public class Main {

    // Database credentials
    private static final String URL = "jdbc:mysql://localhost:3306/companydb";
    private static final String USER = "root";   // change if needed
    private static final String PASS = "root";   // change if needed

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("==== Employee Records System ====");
        System.out.println("1. View All Employees");
        System.out.println("2. Search Employee by ID");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            Statement stmt = con.createStatement();
            ResultSet rs;

            if (choice == 1) {
                // Fetch all employee records
                rs = stmt.executeQuery("SELECT * FROM Employee");
                System.out.println("\nAll Employees:");
                System.out.println("--------------------------------------");
                System.out.printf("%-10s %-15s %-10s\n", "EmpID", "Name", "Salary");
                System.out.println("--------------------------------------");

                while (rs.next()) {
                    System.out.printf("%-10d %-15s %-10.2f\n",
                            rs.getInt("EmpID"),
                            rs.getString("Name"),
                            rs.getDouble("Salary"));
                }

            } else if (choice == 2) {
                System.out.print("Enter Employee ID: ");
                int empid = sc.nextInt();
                rs = stmt.executeQuery("SELECT * FROM Employee WHERE EmpID=" + empid);

                if (rs.next()) {
                    System.out.println("\nEmployee Details:");
                    System.out.println("--------------------------------------");
                    System.out.println("EmpID: " + rs.getInt("EmpID"));
                    System.out.println("Name: " + rs.getString("Name"));
                    System.out.println("Salary: " + rs.getDouble("Salary"));
                } else {
                    System.out.println("No employee found with ID " + empid);
                }
            } else {
                System.out.println("Invalid choice!");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
