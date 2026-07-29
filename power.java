//Two numbers are entered by the user, x and n. Write a function to find the value of one number raised to the power of another i.e. xn.
import java.util.*;
public class power {
    public static int power(int x, int n)
    {
        int result = 1;
        for(int i=1;i<=n;i++)
        {
            result = result*i;
        }
        return result;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int n=sc.nextInt();
        sc.close();
        System.out.println(power(x,n));
    }
}
