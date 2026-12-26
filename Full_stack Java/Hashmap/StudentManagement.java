package Hashmap;
import java.util.HashMap;

class StudentManagement {

    
    public static void main(String[] args) {
            HashMap<String, Integer> stud = new HashMap<>();

        // Add students
        stud.put("Mansi", 98);
        stud.put("Mandar", 90);
        stud.put("Mayu", 67);
        stud.put("Hema", 87);
        System.out.println("All students"+stud);

        String name="Mansi";
        if(stud.containsKey(name))
        {
            System.out.println(name+ "Marks"+stud.get(name));

        }else{
            System.out.println("student Not found");
        }

        stud.put("mansi", 100);
        System.out.println("after upate"+stud);

        //delete
        stud.remove("mayu");
        System.out.println("After Delete"+stud);

    }
}