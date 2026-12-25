import java.util.ArrayList;
import java.util.Scanner;
public class StudentList {

    public static void main(String[] args) {

        ArrayList<String> stud=new ArrayList<String>();
        stud.add("Mansi");
          stud.add("Mandar");
            stud.add("tanu");
              stud.add("Mayu");
               stud.add("Mansi"); 


               System.out.println(stud.get(1));
               for(String name:stud)
               {
                System.out.println(name);
               }

               int[]num={1,2,3,4,5,6,7,8,9};
               for(int n:num)
               {
                System.out.println(n*n);
                
               }
               System.out.println(num.length);
        
               int []numm=new int[5];
               Scanner sc=new Scanner(System.in);
               for(int i=02;i<numm.length;i++)
               {
                System.out.println("Enter from User");
                numm[i]=sc.nextInt();
                
               }
               for(int n:numm){
                System.out.println(n+5);
               }

{

               int sum=0;
               for(int j:numm)
               {
                sum=sum+j;
               }
               System.out.println("Addition of all elements"+sum);
            }


            int maxnum=num[0];
            for(int n:num)
                if(n>maxnum)
            {   
                maxnum=n;

            }

            System.out.println("Maximum No"+maxnum);



            int even=0;
            int odd=0;
            for(int n:num)
                if(n%2==0)    
            {
                even++;
            }
            else{
                odd++;
            }
            System.out.println("even No"+even);
            System.out.println("odd No"+odd);
                int Search=4;
                boolean found=false;
                for(int n:num)
                    if(n==Search)
                {
                    found=true;
                    break;
                }
                System.out.println("element search" +found);
sc.close();

    }
    



}