public class SecondSmallest {
    public static void main(String[] args) {
        
        int[] arr = {30, 10, 50, 20, 10};

        int smallest = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int num : arr) {
            if (num < smallest) {
                second = smallest;
                smallest = num;
            } else if (num < second && num != smallest) {
                second = num;
            }
        }

        if (second == Integer.MAX_VALUE) {
            System.out.println("Second smallest not found");
        } else {
            System.out.println("Second smallest: " + second);
    }
    
}}

