package Hashmap;

import java.util.HashMap;

public class NastedHash {

public static void main(String[] args) {
    HashMap <String ,HashMap<String ,Object>> student=new HashMap<>();
    HashMap<String ,Object>student1=new HashMap<>();

    student1.put("age", 21);
    student1.put("Course","java");
    student1.put("College","Sveri");

    student.put("Rahul",student1);
System.out.println(student);
    System.out.println(student.get("Rahul").get("Course"));
        System.out.println(student.get("Rahul").get("College"));

    

}
    
}
