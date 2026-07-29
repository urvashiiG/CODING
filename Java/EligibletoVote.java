//Write a function that takes in age as input and returns if that person is eligible to vote or not. A person of age > 18 is eligible to vote.
import java.util.*;
public class EligibletoVote {
    public static String Vote(int age)
    {
        if(age>=18)
        {
            String s= "Eligible to vote";
            return s;
        }
        else
        {
            String s= "Not eligible to vote";
            return s;
        }
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        sc.close();
        System.out.println(Vote(age));
    }
}
