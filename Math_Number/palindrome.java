package Math_Number;


import java.util.Scanner;

/**
 * palindrome
 */
public class palindrome {

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number to check palindrome: ");
        int n=sc.nextInt();
        int x,l=0,rev=0;x=n;
        while(x!=0)
        {
        l=x%10;
        rev=rev*10+l;
        x=x/10;
        }
        if(rev==n)
        {
            System.out.println("Palindrome number "+ n);
        }
        else
        {
            System.out.println("Not a Palindrome number "+ n);
        }
        sc.close();

    }
}