package Hashmap;

import java.util.HashMap;

public class Commonelement {
    public static void main(String[] args) {
        int[] arr1 = {10, 20, 30, 40, 50};
int[] arr2 = {20, 40, 60, 80};

        HashMap <Integer,Integer>map=new HashMap<>();

        for(Integer num:arr1)
        {
            map.put(num ,1);
        }
        System.out.println("Common Elements");
        for(int num:arr2)
        {
            if(map.containsKey(num))
            {
                System.out.println(num);
                map.remove(num);
            }
        }
        {

        }
    }
    
}
