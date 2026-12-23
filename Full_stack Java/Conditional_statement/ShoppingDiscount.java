package Conditional_statement;


import java.util.Scanner;

public class ShoppingDiscount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter bill amount: ");
        double bill = sc.nextDouble();

        double discount;

        if (bill < 1000) {
            discount = 0;
        } else if (bill < 5000) {
            discount = 5;
        } else if (bill < 10000) {
            discount = 10;
        } else {
            discount = 15;
        }

        double discountAmount = bill * discount / 100;
        double finalAmount = bill - discountAmount;

        System.out.println("Discount: " + discount + "%");
        System.out.println("Discount Amount: Rs. " + discountAmount);
        System.out.println("Final Bill: Rs. " + finalAmount);

        sc.close();
    }
}

