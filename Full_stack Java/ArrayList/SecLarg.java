public class SecLarg {

    public static void main(String[] args) {
        
          int[] num = {1,2,3,4,5,6,7,8};

          int largest=Integer.MIN_VALUE;
          int SecondLargest=Integer.MIN_VALUE;

          for(int n:num)
            if(n>largest)
            {
                SecondLargest=largest;
                largest=n;

            }
            else if(n!=largest&& n>SecondLargest)
            {
                SecondLargest=n;
            }
    
    if(SecondLargest==Integer.MIN_VALUE)
    {
        System.out.println("second lagest No is not found");
    }else
    {
        System.out.println("Second Lagest"+SecondLargest);
    }
    
}
}