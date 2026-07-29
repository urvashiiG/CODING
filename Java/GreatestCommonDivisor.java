//Write a function that calculates the Greatest Common Divisor of 2 numbers. 
import java.util.*;
public class GreatestCommonDivisor
{
    public static int gcd(int a, int b)
    {
        for(int i=Math.min( a, b);i>=1;i--)
        {
            if(a%i==0 && b%i==0)
            {
                return i;
            }
        }
        return 1;
    }
public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter two numbers:");
    int a=sc.nextInt();
    int b=sc.nextInt();
    System.out.println(gcd(a,b));
    sc.close();
}
}