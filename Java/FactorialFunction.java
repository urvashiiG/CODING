import java.util.*;
public class FactorialFunction {
 public static int Factorial(int n)
 {
    if(n==0)
    {
        return 1;
    }
    else{
        return n * Factorial(n-1);
 }
}
public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    sc.close();
    System.out.println("Factorial of "+ n +" is "+Factorial(n));
}
}