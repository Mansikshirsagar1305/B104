package Hashmap;

import java.util.HashMap;
import java.util.Scanner;

public class Getstudentmarks {
    public static void main(String[] args) {
         /*    String []name={"Masni","Mandar","Mayu","Hema","Shweta"};
        int []marks={98,90,67,87,55};

        HashMap<String,Integer>stud=new HashMap<>();
        for(int i=0;i<name.length;i++)
        {
            stud.put(name[i], marks[i]);
        }
        System.out.println(stud);

*/

        HashMap<String,Integer>stud=new HashMap<>();

        stud.put("Mansi", 101);
         stud.put("Mans", 102);
          stud.put("Mandar", 103);
           stud.put("Mayu", 104);
        Scanner sc=new Scanner(System.in);
        System.out.println("Eneter the Name");
       String names= sc.nextLine();

       System.out.println("Eneter the Name");
       if(stud.containsKey(names))
       {
        System.out.println("Marks:"+stud.get(names));
       }else{
        System.out.println("Student is Not Found");
       }
    }
    
}
