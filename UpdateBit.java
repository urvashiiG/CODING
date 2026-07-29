import java.util.*;
public class UpdateBit {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int bitopr, newNumber ;
        System.out.println("Enter a number to perform Bit Manipulation: ");
        int n = sc.nextInt();
        System.out.println("Enter a position to perform Bit Manipulation: ");
        int pos= sc.nextInt();
        System.out.println("Enter the operation to perform: ");
        int opr = sc.nextInt();
        sc.close();
        bitopr = 1<<pos;
        if(opr == 1) //SET MANIPULATION 
        {
             newNumber = bitopr | n;
        }
        else
        {
          int notBit = ~(bitopr);
          newNumber = notBit & n; 
        }
        System.out.println("Result: " + newNumber);  
    }
}
