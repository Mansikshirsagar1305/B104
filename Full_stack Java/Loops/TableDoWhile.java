package Loops;


import java.util.Scanner;

public class TableDoWhile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        int i = 1;

        do {
            System.out.println(num + " x " + i + " = " + (num * i));

            i++;

        } while (i <= 10);
    }
}

