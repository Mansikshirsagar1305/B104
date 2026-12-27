package Hashmap;

import java.util.HashMap;

public class EmployeeManagement {
    public static void main(String[] args) {

        HashMap<Integer, String> emp = new HashMap<>();

        // Add employees
        emp.put(101, "Mansi");
        emp.put(102, "Mandar");
        emp.put(103, "Mayu");
        emp.put(104, "Hema");

        // Display employees
        System.out.println("Employee Details: " + emp);

        // Search employee
        int id = 101;

        if (emp.containsKey(id)) {
            System.out.println("Employee Name: " + emp.get(id));
        } else {
            System.out.println("Employee Not Found");
        }

        // Update employee
        emp.put(101, "Mansi Kshirsagar");

        System.out.println("After Update: " + emp);

        // Delete employee
        emp.remove(104);

        System.out.println("After Delete: " + emp);

        // Total employees
        System.out.println("Total Employees: " + emp.size());
    }
}
