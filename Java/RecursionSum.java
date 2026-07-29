public class RecursionSum {
    public static void printsum(int i, int n, int sum)
    {
        if(i==n)
        {
             sum+=i;
            System.out.println(sum);
            return;
        }
        printsum(i+1, n, sum+i);
    }
    public static void main(String args[])
    {
        int n=5;
        printsum(1, n, 0);
    }
}
