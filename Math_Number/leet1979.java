package Math_Number;


public class leet1979 {

    public static int findGCD(int[] nums) {

        int min = nums[0];
        int max = nums[0];

        // Find minimum and maximum
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] < min) {
                min = nums[i];
            }

            if (nums[i] > max) {
                max = nums[i];
            }
        }

        // Euclidean Algorithm
        int a = min;
        int b = max;

        while (b != 0) {

            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public static void main(String[] args) {

        int[] nums = {2, 5, 6, 9, 10};

        System.out.println(findGCD(nums));
    }
}