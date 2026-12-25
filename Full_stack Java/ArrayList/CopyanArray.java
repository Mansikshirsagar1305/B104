public class CopyanArray {
    public static void main(String[] args) {
        


        

        int[] arr1 = {10, 20, 30, 40, 50};

        int [] arr2=new int[arr1.length];

        for(int i=1;i<arr1.length;i++)
        {
            arr2[i]=arr1[i];

        }
        for(int n:arr2)
        {
            System.out.println(n+"");
        }



    }
}

    