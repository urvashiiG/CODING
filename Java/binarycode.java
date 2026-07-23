//Get a number from a user and convert it into binary number and then count ones.
import java.util.*;
class binarycode
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int n=sc.nextInt();
        if(n<0)
       {
              System.out.println("Negative numbers are not allowed.");
         }
         else
         {
        String binary=Integer.toBinaryString(n);
        System.out.println("Binary representation: "+binary);
        int count=0;
        for(int i=0;i<binary.length();i++)
        {
            if(binary.charAt(i)=='1')
            {
                count++;
            }
        }
        System.out.println("Number of ones in binary representation: "+count);
    }
}
}
