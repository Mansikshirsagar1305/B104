//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package EmployeeManagementSystem.src;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // Create EmployeeService object
    static EmployeeService service = new EmployeeService();

    // Read integer safely
    public static int readInt(String message) {

        while (true) {

            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");
            }
        }
    }

    // Read double safely
    public static double readDouble(String message) {

        while (true) {

            try {
                System.out.print(message);

                double value = Double.parseDouble(sc.nextLine().trim());

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.println("Please enter a valid salary!");

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid salary!");
            }
        }
    }

    // Read text
    public static String readText(String message) {

        while (true) {

            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be empty!");
        }
    }

    // Accept Employee Details
    public static Employee getEmployeeDetails(int id) {

        System.out.println("\nEnter Employee Details");

        String name = readText("Enter Name: ");

        String email = readText("Enter Email: ");

        String department = readText("Enter Department: ");

        double salary;

        do {
            salary = readDouble("Enter Salary: ");

            if (salary < 0) {
                System.out.println("Salary cannot be negative!");
            }

        } while (salary < 0);

        String contact = readText("Enter Contact Number: ");

        return new Employee(
                id, name, email, department, salary, contact
        );
    }

    // Main Method
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("    EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("=================================");

            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Search By Department");
            System.out.println("7. Find Highest Salary");
            System.out.println("8. Sort Employees By Salary");
            System.out.println("9. Count Employees");
            System.out.println("10. Exit");

            System.out.println("=================================");

            choice = readInt("Enter Your Choice: ");

            switch (choice) {

                // 1. Add Employee
                case 1:

                    int id = readInt("Enter Employee ID: ");

                    Employee employee = getEmployeeDetails(id);

                    service.addEmployee(employee);

                    break;

                // 2. View Employees
                case 2:

                    service.viewEmployees();

                    break;

                // 3. Search Employee
                case 3:

                    int searchId = readInt("Enter Employee ID: ");

                    service.searchEmployee(searchId);

                    break;

                // 4. Update Employee
                case 4:

                    int updateId = readInt("Enter Employee ID: ");

                    Employee updatedEmployee =
                            getEmployeeDetails(updateId);

                    service.updateEmployee(
                            updateId,
                            updatedEmployee.getName(),
                            updatedEmployee.getEmail(),
                            updatedEmployee.getDepartment(),
                            updatedEmployee.getSalary(),
                            updatedEmployee.getContact()
                    );

                    break;

                // 5. Delete Employee
                case 5:

                    int deleteId = readInt("Enter Employee ID: ");

                    service.deleteEmployee(deleteId);

                    break;

                // 6. Search By Department
                case 6:

                    String department =
                            readText("Enter Department: ");

                    service.searchByDepartment(department);

                    break;

                // 7. Highest Salary
                case 7:

                    service.highestSalaryEmployee();

                    break;

                // 8. Sort By Salary
                case 8:

                    service.sortEmployeesBySalary();

                    break;

                // 9. Count Employees
                case 9:

                    service.countEmployees();

                    break;

                // 10. Exit
                case 10:

                    System.out.println(
                            "Thank you for using Employee Management System!"
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice! Please select between 1 and 10."
                    );
            }

        } while (choice != 10);

        sc.close();
    }
}
