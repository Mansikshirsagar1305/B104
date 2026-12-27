package Hashmap;

import java.util.HashMap;

public class Nonrepeting {
    public static void main(String[] args) {
        
        int []num={10,20,30,10,20,30,40,20,10};
         HashMap<Integer,Integer>s=new HashMap<>();
         for(Integer n:num)
         {
            if(s.containsKey(n))

                {
                    s.put(n,s.get(n)+1);
                }else{
                    s.put(n, 1);
                }

            
         }

         for(Integer nums:s.keySet())
            if(s.get(nums)==1)
         {
            System.out.println("Non repeting values="+nums);
            break;
         }
    }
    
}
