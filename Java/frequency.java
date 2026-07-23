import java.util.*;
class frequency
{
    public static void main(String args[])
    {
        int count=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any string: ");
        String s = sc.nextLine();
        System.out.println("Enter any character: ");
        char c= sc.next().charAt(0);
        for(int i=0; i<s.length(); i++)
        {
            if(s.charAt(i)==c)
            {
                count++;
            }
        }
        System.out.println(count);

    }
}