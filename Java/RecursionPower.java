public class RecursionPower {
    public static int calcpower(int x, int n)
    {
        if(n==0)
        {
            return 1;
        }
        if(x==0)
        {
            return 0;
        }
        int result = x * calcpower(x, n-1);
        return result;
    }
    public static void main(String args[])
    {
        int x=2, n=5;
        System.out.println(calcpower(x, n));
    }
    
}
