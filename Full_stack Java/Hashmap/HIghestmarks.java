package Hashmap;
import java.util.*;
public class HIghestmarks {
    public static void main(String[] args) {
        
      

        HashMap<String,Integer>stud=new HashMap<>();
        stud.put("Mansi", 101);
         stud.put("Mans", 102);
          stud.put("Mandar", 103);
           stud.put("Mayu", 104);
       
        System.out.println(stud);
        String topper="";

        int high=Integer.MIN_VALUE;
        for(String names:stud.keySet()){
            int marks=stud.get(names);
            if(marks>high)
            {
                high=marks;
                topper=names;
            }
        }
            System.out.println("Topper:"+topper);
            System.out.println("Highest value"+high);
        
    }
    
}
