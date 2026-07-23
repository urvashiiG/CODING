public class tilesmove {
    public static int tiles(int n, int m)
    {
        if(n==m)
        {
            return 2;
        }
        if(n<m)
        {
            return 1;
        }
        //vertically
        int vertical = tiles(n-m, m);
        //horizontally
        int horizontal = tiles(n-1, m);
        // return the sum of both paths
        return vertical + horizontal;
    }
    public static void main(String args[])
    {
        int n = 3;
        int m = 3;
        System.out.println(tiles(n, m));
    }
}