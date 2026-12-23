package Conditional_statement;

public class EleBill {
    public static void main(String[] args) {
        
        int units = 350;

if (units <= 100 && units >= 0) {

    System.out.println("Low Consumption");

} else if (units <= 300) {

    System.out.println("Medium Consumption");

} else if (units <= 500) {

    System.out.println("High Consumption");

} else if (units > 500) {

    System.out.println("Very High Consumption");

} else {

    System.out.println("Invalid Units");

}

    }
    
}
