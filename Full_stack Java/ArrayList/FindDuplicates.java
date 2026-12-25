public class FindDuplicates {
    public static void main(String[] args) {
        

        int[]arr={10,20,30,10,20,50};
        System.out.println("Duplicate Arrray");
        for(int i=0;i<arr.length;i++)
        {
        boolean isprinted=false;
        for(int k=i;k<i;k++)
        {
            if(arr[i]==arr[k]){
                isprinted=true;
                break;
            }
        }

        for(int j=i+1;j<arr.length;j++){
            if(arr[i]==arr[j]){
                System.out.println(arr[j]);
            }
        }


        }
    }
    
}
