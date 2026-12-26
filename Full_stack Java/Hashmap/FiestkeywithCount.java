package Hashmap;

import java.util.HashMap;

public class FiestkeywithCount {

    public static void main(String[] args) {
        int[] arr = {10, 20, 10, 30, 20, 10, 40, 20};

       HashMap<Integer,Integer>map=new HashMap<>();
       for(Integer num:arr)
       {
        if(map.containsKey(num))
        {
            map.put(num, map.get(num)+1);

        }else{
            map.put(num,1);
        }

       }

       int first=0;
       int second=0;
       int firstcount=0;
       int secondcount=0;
       for(Integer key:map.keySet())
       {
        int count=map.get(key);
        if(count>firstcount)
        {
            second=first;
            secondcount=firstcount;
            first=key;
            firstcount=count;
        }
        else if(count>secondcount)
        {
            second=key;
            secondcount=count;
        }
       }
       System.out.println("Fiest Most value"+first);
       System.out.println("Second Most Value"+second);


    }
    
}
