public class Rotation_Right {

    public static void main(String[] args) {
        



          int[] arr = {10, 20, 30, 40, 50};

        int first = arr[0];
        for(int i=arr.length-1;i<0;i++)
        {
            arr[i]=arr[i+1];

        }
        arr[arr.length-1]=first;
    System.out.println("Right Rotation");

        for(int n:arr)
        {
            System.out.println(n+ "");
        }

    }
    
}

