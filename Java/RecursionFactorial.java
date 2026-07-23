public class RecursionFactorial {
    public static int calcfactorial(int n)
    {
        if(n==1||n==0)
        {
            return 1;
        }
        int result = n * calcfactorial(n-1);
        return result;
    }
    public static void main(String args[])
    {
        int n=5;
        System.out.println(calcfactorial(n));
    }
    
}
