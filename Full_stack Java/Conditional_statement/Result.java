package Conditional_statement;






    import java.util.Scanner;

public class Result {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks: ");

        int marks = sc.nextInt();

        if (marks >= 40) {

            System.out.println("Congratulations! You Passed");

        } else {

            System.out.println("Sorry! You Failed");

        }

        sc.close();

    }
}

    

