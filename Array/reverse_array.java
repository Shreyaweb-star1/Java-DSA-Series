package Array;

public class reverse_array
{
     static int[] reverseArray(int arr[])
   {
    int left=0;
    int right=arr.length-1;
    while(left<right)
        {
        int temp=arr[left];
        arr[left]=arr[right];
        arr[right]=temp;
        left++;
        right--;
    }
    return arr;
}

    public static void main(String args[])
    {
        int arr[]={1,2,3,4,5,6};
        int result[]=reverseArray(arr);
         System.out.print("Reverse array:- ");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
