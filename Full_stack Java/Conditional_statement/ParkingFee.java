package Conditional_statement;




    
import java.util.Scanner;

public class ParkingFee {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter parking hours: ");
        int hours = sc.nextInt();

        int fee;

        if (hours <= 0) {
            System.out.println("Invalid parking hours");
        } else if (hours <= 2) {
            fee = 30;
            System.out.println("Parking Fee: Rs. " + fee);
        } else if (hours <= 5) {
            fee = 60;
            System.out.println("Parking Fee: Rs. " + fee);
        } else {
            fee = 100;
            System.out.println("Parking Fee: Rs. " + fee);
        }

        sc.close();
    }
}

    

