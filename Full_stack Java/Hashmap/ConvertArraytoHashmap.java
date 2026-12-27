package Hashmap;

import java.util.HashMap;

public class ConvertArraytoHashmap {

    public static void main(String[] args) {
        String []name={"Masni","Mandar","Mayu","Hema","Shweta"};
        int []marks={98,90,67,87,55};

        HashMap<String,Integer>stud=new HashMap<>();
        for(int i=0;i<name.length;i++)
        {
            stud.put(name[i], marks[i]);
        }
        System.out.println(stud);
    }

    
}
