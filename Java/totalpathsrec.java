public class totalpathsrec {
    public static int totalpaths(int i, int j, int m, int n)
    {   if(i>=m || j>=n)
    {
        return 0;
    }
        if(i==m-1 && j==n-1)
        {
            return 1;
        }
        // move downwards
        int downpaths = totalpaths(i+1, j, m, n);
        // move rightwards
        int rightpaths = totalpaths(i, j+1, m, n);
        // return the sum of both paths
        return downpaths + rightpaths;
    }
    public static void main(String args[])
    {
        int m = 3;
        int n = 3;
        System.out.println(totalpaths(0, 0, m, n));
    }
}