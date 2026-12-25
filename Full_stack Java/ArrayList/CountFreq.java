public class CountFreq {
    public static void main(String[] args) {
        
        int []num={10,20,10,34,10,40,89};

        int search=10;
        int count=0;
        for(int n:num)
            if(n==search)
        {
            count++;
        }
        System.out.println("Frequency"+count);
    }
    
    
}
