//Write a program to print Fibonacci series of n terms where n is input by user :
import java.util.*;
public class fibonacciseries
{
    public static int fibonacci(int n)
    {   
        if(n==0)
        return 0;
        if(n==1)
        return 1;
        return fibonacci(n-1)+fibonacci(n-2);
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.close();
        for(int i=0;i<n;i++)
        {
        System.out.print(fibonacci(i)+ " ");
        }
    }
}
    

