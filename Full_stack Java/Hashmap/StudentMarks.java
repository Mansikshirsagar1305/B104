package Hashmap;
import java.util.HashMap;
public class StudentMarks {
   public static void main(String[] args) {

    HashMap<String,Integer> StudentMarks=new HashMap<>();
    System.out.println(StudentMarks.getClass().getSimpleName());
    StudentMarks.put("Mansi",101);
     StudentMarks.put("Mandar",102);
      StudentMarks.put("Mayu",103);
       StudentMarks.put("Hema",104);
    System.out.println(StudentMarks);
    System.out.println(StudentMarks.get("Mansi"));
    //check whether key contains
    System.out.println(StudentMarks.containsKey("Mansi"));
    //check wether contains value
    System.out.println(StudentMarks.containsValue(104)); 

    StudentMarks.replace("Hema",106);
    System.out.println(StudentMarks);
    //System.out.println(StudentMarks);
   StudentMarks.remove("Mansi",101);
   System.out.println(StudentMarks);
   System.out.println(StudentMarks.size());
   for(String name:StudentMarks.keySet())
   {
    System.out.println(name);

   }

   for(HashMap.Entry<String,Integer>entry:StudentMarks.entrySet()){
    System.out.println("Name:"+ entry.getKey());
    System.out.println("Value:"+ entry.getValue());
   }

   StudentMarks.forEach((Name,value)->
{
    System.out.println(Name+ "="+value);
});


    
   }

    
}
