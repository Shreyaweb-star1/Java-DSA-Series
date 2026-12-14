package Math_Number;

import java.util.Scanner;

class ArmstrongNumber {

    static boolean isArmstrong(int n) {

        if (n < 0) {
            return false;
        }

        int original = n;
        int temp = n;
        int digits = 0;

        // Count number of digits
        do {
            digits++;
            temp /= 10;
        } while (temp > 0);

        temp = n;
        long sum = 0;

        // Extract digits and calculate powers
        do {
            int digit = temp % 10;

            long power = 1;

            for (int i = 1; i <= digits; i++) {
                power *= digit;
            }

            sum += power;
            temp /= 10;

        } while (temp > 0);

        return sum == original;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (isArmstrong(n)) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }

        sc.close();
    }
}