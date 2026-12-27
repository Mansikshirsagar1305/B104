package Conditional_statement;


import java.util.Scanner;

public class MovieTicket {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        int price;

        if (age < 0) {
            System.out.println("Invalid age");
        } else if (age < 5) {
            price = 0;
            System.out.println("Ticket is Free");
        } else if (age <= 12) {
            price = 100;
            System.out.println("Ticket Price: Rs. " + price);
        } else if (age <= 59) {
            price = 200;
            System.out.println("Ticket Price: Rs. " + price);
        } else {
            price = 120;
            System.out.println("Ticket Price: Rs. " + price);
        }

        sc.close();
    }
}
