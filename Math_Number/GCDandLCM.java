package Math_Number;

import java.util.Scanner;

public class GCDandLCM {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        int a = num1;
        int b = num2;

        // Calculate GCD
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        int gcd = a;

        // Calculate LCM
        int lcm = (num1 / gcd) * num2;

        System.out.println("GCD = " + gcd);
        System.out.println("LCM = " + lcm);
        sc.close();
    }
}