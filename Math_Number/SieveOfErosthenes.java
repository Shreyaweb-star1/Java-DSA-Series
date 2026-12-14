package Math_Number;

public class SieveOfErosthenes {
    public int CountPrimes(int range)
    {
        boolean[] isPrime=new boolean[range+1];
        //Assume all numbers true, excluding 0 and 1 so start from 2
        for(int n=2;n<range;n++)
        {
                isPrime[n]=true;
        }
        //cross out numbers that are not prime.
        for(int currentn=2;currentn*currentn<range;currentn++)
        {
            if(isPrime[currentn]==true)
            {
                for(int multi=currentn*currentn; multi<range;multi += currentn)
                {
                    isPrime[multi]=false;
                }
            }
        }
int primeCount=0;
for(int n=2;n<range;n++)
{
    if(isPrime[n])
    {
        System.out.print(n + " "); 
        primeCount++;
    }
}
System.out.println();
return primeCount;
  }

  public static void main(String args[])
  {
    SieveOfErosthenes prime=new SieveOfErosthenes();
    int n=30;
    int count=prime.CountPrimes(n);
    System.out.println("Number of prime numbers less than " + n + " = " + count);
  }
}
