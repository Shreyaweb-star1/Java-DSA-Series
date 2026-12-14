package Math_Number;

class MyPow {

    public double myPow(double x, int n) {
        long exp = n;

        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }

        double ans = 1.0;
        double base = x;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                ans *= base;
            }

            base *= base;
            exp >>= 1;
        }

        return ans;
    }

    public static void main(String[] args) {

        MyPow obj = new MyPow();

        double x = 2.0;
        int n = 10;

        double result = obj.myPow(x, n);

        System.out.println("Answer: " + result);
    }
}
