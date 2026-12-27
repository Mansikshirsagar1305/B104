package Hashmap;

import java.util.HashMap;

public class Pairofno {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15, 3, 6};
int target = 9;

HashMap<Integer,Integer>map=new HashMap<>();

for(int num:arr)
{
    int complement=target-num;



if(map.containsKey(complement))
{
    System.out.println(complement+"+"+num+"="+target);
}

map.put(num, 1);
}
    }
    
}
