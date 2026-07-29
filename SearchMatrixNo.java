import java.util.*;
public class SearchMatrixNo {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int row=sc.nextInt();
        System.out.println("Enter the number of columns: ");
        int col=sc.nextInt();
        int a[][]=new int[row][col];
        System.out.println("Enter the matrix elements: ");
        sc.close();
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("The matrix is: ");
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                System.out.print(a[i][j]+
                " ");
            }
            System.out.println();
        }
        System.out.println("Enter the number to be Searched: ");
        int number=sc.nextInt();
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                if(a[i][j]==number)
                {
                System.out.print("The number is at the indices of: "+ i +","+ j +
                " ");
                }
            }
        }
    }
}
