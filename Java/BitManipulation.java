import java.util.*;
public class BitManipulation {
    public static void main(String args[])
    {
        //GET BIT
        int n=5; //0101
        int pos=3;
        int bitMask=1<<pos;
        if((bitMask & n)==0)
        {
            System.out.println("Bit was Zero");
        }
        else 
        {
            System.out.println("Bit was One");
        }
        //SET BIT
        
        int n1=5; //0101
        int pos1=1;
        int bitMask1=1<<pos1;
        int newNumber=bitMask1 | n1;
        System.out.println(newNumber);
        
        //CLEAR BIT
        int n2 =5;
        int pos2 =2;
        int bitMask2 = 1<<pos2;
        int notBit= ~(bitMask2);
        int newNumber1= notBit & n2;
        System.out.println(newNumber1);


    }
}