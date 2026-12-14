package Two_Pointer;

import java.util.Arrays;

class SquaresOfSortedArray {
    static int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        int left = 0, right = n - 1, pos = n - 1;

        while (left <= right) {
            int lSq = nums[left] * nums[left];
            int rSq = nums[right] * nums[right];
            if (lSq > rSq) {
                res[pos] = lSq;
                left++;
            } else {
                res[pos] = rSq;
                right--;
            }
            pos--;
        }

        return res;
    }

    static void main(String[] args) {
        int[] nums = {-4, -1, 0, 3, 10};
        System.out.println(Arrays.toString(sortedSquares(nums)));
    }
}