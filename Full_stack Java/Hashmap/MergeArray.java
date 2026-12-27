package Hashmap;

import java.util.HashMap;

public class MergeArray {
    public static void main(String[] args) {
        int[]arr1={10,20,30,};
        int[]arr2={40,50,60};
        HashMap<Integer,Integer>s=new HashMap<>();

          for(Integer n:arr1)
         {
            if(s.containsKey(n))

                {
                    s.put(n,s.get(n)+1);
                }else{
                    s.put(n, 1);
                }
            }

                  for(Integer n:arr2)
         {
            if(s.containsKey(n))

                {
                    s.put(n,s.get(n)+1);
                }else{
                    s.put(n, 1);
                }


    }
    System.out.println("Merged Array"+s);
}
}
