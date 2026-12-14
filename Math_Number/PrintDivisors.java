package Math_Number;

public class PrintDivisors {
    public static void main(String[] args) {

        int n = 36;
        int i;

        // Print smaller divisors
        for (i = 1; i <= n / i; i++) {

            if (n % i == 0) {
                System.out.print(i + " ");
            }
        }

        // Print larger divisors in ascending order
        for (int j = i - 1; j >= 1; j--) {

            if (n % j == 0 && j != n / j) {
                System.out.print(n / j + " ");
            }
        }
    }
}
