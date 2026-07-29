//Write a function that takes in the radius as input and returns the circumference of a circle.
import java.util.*;
public class circumference {
    public static float circum(int r)
    {
        float c = 2*3.14f*r;
        return c;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int r = sc.nextInt();
        sc.close();
        System.out.println("The circumference of the circle is: " + circum(r));
    }
}
