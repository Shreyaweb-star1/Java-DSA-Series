package Math_Number;

import java.util.Scanner;

class HappyNumber {

    static boolean isHappy(int n) {
        int slow = n;
        int fast = nextSum(n);

        while (fast != 1 && slow != fast) {
            slow = nextSum(slow);
            fast = nextSum(nextSum(fast));
        }

        return fast == 1;
    }

    private static int nextSum(int num) {
        int sum = 0;

        while (num > 0) {
            int d = num % 10;
            sum += d * d;
            num /= 10;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println(isHappy(n));

        sc.close();
    }
}