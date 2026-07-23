import java.util.*;
public class stringfunc {
    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str=sc.next();
        String str1=sc.next();
        sc.close();
        String newString = str + str1;
        String newString1 = str + " " + str1;
        System.out.println(str);
        System.out.println(str1);
        System.out.println(newString);
        System.out.println(newString1);
        System.out.println(newString.length());
        System.out.println(newString1.length());
        for(int i=0;i<newString.length();i++)
        {
            System.out.println(newString.charAt(i));
        }
        for(int i=0;i<newString1.length();i++)
        {
            System.out.println(newString1.charAt(i));
        }
        System.out.println(newString.equals(newString1));
        System.out.println(newString.substring(0,4));
    }
}
