package Loops;


import java.util.Scanner;

public class SumDoWhile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        int sum = 0;
        int i = 1;

       
            do {
                sum = sum + i;
                i++;

            } while (i <= num);
        
        System.out.println("Sum = " + sum);
    }
}
