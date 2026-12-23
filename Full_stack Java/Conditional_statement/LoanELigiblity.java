package Conditional_statement;

public class LoanELigiblity {
    public static void main(String[] args) {
        
    
    int age = 25;
double salary = 35000;

if (age >= 21) {

    if (salary >= 25000) {

        System.out.println("Loan Eligible");

    } else {

        System.out.println("Salary is insufficient");

    }

} else {

    System.out.println("Age criteria not satisfied");

}


}
}
