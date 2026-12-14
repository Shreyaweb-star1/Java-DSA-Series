package Array;

public class move_zeros {
    static int[] moveZeros(int arr[]){
        int i=0,j=0;
        for(i=0;i<arr.length;i++)
        {
            if(arr[i]!=0)
            {
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
        }
        return arr;
    }
   public static void main(String args[]) {
        int arr[] = {0, 1, 0, 3, 12};
        int result[] = moveZeros(arr);

        System.out.print("After moving zeros:- ");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}