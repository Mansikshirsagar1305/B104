public class Average {
    public static void main(String[] args) {




        
      int[] num = {1,2,3,4,5,6,7,8};
        
               int sum=0;
               for(int i=0;i<num.length;i++)
               {
                
                sum=sum+num[i];
               }
                double avg=(double)sum/num.length;
                System.out.println("Average of Num"+ avg);

               
        
    }
    
}
