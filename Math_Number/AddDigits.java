package Math_Number;

public class AddDigits {
    static int addDigits(int num)
    {
        while(num>=10)
        {
            int sum=0;
            while(num>0)
            {
                int d=num%10;
                sum=sum+d;
                num=num/10;
            }
            num=sum;
        }
        return num;
    }
    public static void main(String args[])
    {
        int ans=addDigits(152);
        System.out.println(ans);
    }
}
