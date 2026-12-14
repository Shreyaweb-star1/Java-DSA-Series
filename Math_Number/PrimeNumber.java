package Math_Number;

public class PrimeNumber {

    public static void main(String[] args) {

        int n = 29;
        boolean isPrime = true;

        if (n <= 1) {
            isPrime = false;
        } 
        else {

            for (int i = 2; i <= n / i; i++) {

                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("Prime");
        } 
        else {
            System.out.println("Not Prime");
        }
    }
}