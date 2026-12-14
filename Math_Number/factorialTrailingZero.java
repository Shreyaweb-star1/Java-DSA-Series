package Math_Number;
public class factorialTrailingZero {
    static int trailingZero(int n)
    {
        int count=0;
        while(n>=5)
        {
            n=n/5;
            count=count+n;
        }
        return count;
    }
    public static void main(String args[])
    {
        int ans=trailingZero(125);
        System.out.println("Factorial trailing zero: "+ans);
    }
}
