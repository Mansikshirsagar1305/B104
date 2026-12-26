package Hashmap;

import java.util.HashMap;

public class LowestMarks {
    public static void main(String[] args) {
        
         HashMap<String,Integer>stud=new HashMap<>();
        stud.put("Mansi", 101);
         stud.put("Mans", 102);
          stud.put("Mandar", 103);
           stud.put("Mayu", 104);
       
        System.out.println(stud);
        String looser="";

        int low=Integer.MAX_VALUE;
        for(String names:stud.keySet()){
            int marks=stud.get(names);
            if(marks<low)
            {
                low=marks;
                looser=names;
            }
        }
            System.out.println("Topper:"+looser);
            System.out.println("Highest value"+low);
        
    }
    
}
