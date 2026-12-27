package EmployeeManagementSystem.src;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Comparator;
import java.util.Scanner;

public class EmployeeService {

    // Store all employee objects
    private ArrayList<Employee> employees = new ArrayList<>();

    // Store unique employee IDs
    private HashSet<Integer> employeeIds = new HashSet<>();

    // 1. Add Employee
    public void addEmployee(Employee employee) {

        // Check duplicate ID
        if (employeeIds.contains(employee.getId())) {
            System.out.println("Employee ID already exists!");
            return;
        }

        // Check negative salary
        if (employee.getSalary() < 0) {
            System.out.println("Salary cannot be negative!");
            return;
        }

        employees.add(employee);
        employeeIds.add(employee.getId());

        System.out.println("Employee added successfully!");
    }

    // 2. View All Employees
    public void viewEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        for (Employee employee : employees) {
            employee.display();
        }
    }

    // 3. Search Employee By ID
    public void searchEmployee(int id) {

        for (Employee employee : employees) {

            if (employee.getId() == id) {
                System.out.println("Employee Found!");
                employee.display();
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    // 4. Update Employee
    public void updateEmployee(int id, String name,
                               String email, String department,
                               double salary, String contact) {

        if (salary < 0) {
            System.out.println("Salary cannot be negative!");
            return;
        }

        for (Employee employee : employees) {

            if (employee.getId() == id) {

                employee.setName(name);
                employee.setEmail(email);
                employee.setDepartment(department);
                employee.setSalary(salary);
                employee.setContact(contact);

                System.out.println("Employee updated successfully!");
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    // 5. Delete Employee
    public void deleteEmployee(int id) {

        for (Employee employee : employees) {

            if (employee.getId() == id) {

                employees.remove(employee);
                employeeIds.remove(id);

                System.out.println("Employee deleted successfully!");
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    // 6. Search By Department
    public void searchByDepartment(String department) {

        boolean found = false;

        for (Employee employee : employees) {

            if (employee.getDepartment()
                    .equalsIgnoreCase(department)) {

                employee.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found in this department!");
        }
    }

    // 7. Find Highest Salary Employee
    public void highestSalaryEmployee() {

        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        Employee highest = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .orElse(null);

        if (highest != null) {
            System.out.println("Employee with Highest Salary:");
            highest.display();
        }
    }

    // 8. Sort Employees By Salary
    public void sortEmployeesBySalary() {

        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .forEach(Employee::display);
    }

    // 9. Count Total Employees
    public void countEmployees() {

        System.out.println(
                "Total Employees: " + employees.size()
        );
    }
}
