public class Remove_Duplicate {
    public static void main(String[] args) {
        
          int[]arr={10,20,30,10,20,50};
          int []newarr=new int[arr.length];
          int index=0;
        
        for(int i=0;i<arr.length;i++)
        {
        boolean duplicate=false;
        for(int j=0;j<index;j++)
        {
            if(arr[i]==newarr[j])
            {
                duplicate=true;
                break;
            }
        }
            if(!duplicate)
            {
                newarr[index]=arr[i];
                index++;

            }
        }
    
            System.out.println("Array without Duplicates");
            for(int i=0;i<index;i++)
            {
                System.out.println(newarr[i]+"");
            }
        
        
    }
    
}
