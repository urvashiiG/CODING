//Find the maximum & minimum number in an array of integers. 
import java.util.*;
public class array1 {
    public static void main(String args[])
    {
        int min=0,max=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of an Array: ");
        int n=sc.nextInt();
        sc.close();
        int ar[]=new int[n];
        System.out.println("Enter the elements of an Array: ");
        for(int i=0;i<n;i++)
        {
            ar[i]= sc.nextInt();
        }
        System.out.println("The array elements are: ");
        for(int i=0;i<n;i++)
        {
            System.out.print(ar[i]+" ");
        }
         System.out.println();
         for(int i=0;i<n;i++)
        {
            if(ar[i]>max)
            {
                max = ar[i];
            }
        }
        System.out.println("The maximum number in an array is: "+ max );
        for(int i=0;i<n;i++)
        {   
            if (i==0)
            {
                min=ar[i];
            }
            if(ar[i]<min)
            {
                min = ar[i];
            }
        }
        System.out.println("The minimum number in an array is: "+ min );
    }
}