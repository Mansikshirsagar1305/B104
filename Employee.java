package EmployeeManagementSystem.src;

public class Employee {

    // 1. Private variables (Encapsulation)
    private int id;
    private String name;
    private String email;
    private String department;
    private double salary;
    private String contact;

    // 2. Parameterized Constructor
    public Employee(int id, String name, String email,
                    String department, double salary,
                    String contact) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.contact = contact;
    }

    // 3. Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public String getContact() {
        return contact;
    }

    // 4. Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    // 5. Display employee details
    public void display() {

        System.out.println("----------------------------------");

        System.out.println("Employee ID : " + id);
        System.out.println("Name        : " + name);
        System.out.println("Email       : " + email);
        System.out.println("Department  : " + department);
        System.out.println("Salary      : " + salary);
        System.out.println("Contact     : " + contact);

        System.out.println("----------------------------------");
    }
}
