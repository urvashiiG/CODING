import java.util.*;
public class subset {
    public static void printsubset(int n, ArrayList<Integer> arr)
    {
        if(n==0)
        {
            System.out.println(arr);
            return;
        }
       //add hoga
       arr.add(n);
       printsubset(n-1, arr);
       //remove hoga
         arr.remove(arr.size()-1);
         printsubset(n-1, arr);
    }
    public static void main(String args[])
    {
        int n=3;
        ArrayList<Integer> arr = new ArrayList<>();
        printsubset(n, arr);
}
    
}
