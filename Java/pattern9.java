import java.util.*;
public class pattern9 {
    public static void halfpyr(int i){
        for(int j=0;j<=i;j++){
            System.out.print("*");
        }
        System.out.println();
    }
     public static void main(String args[]){
        int i;
     Scanner sc=new Scanner(System.in);
      int n =sc.nextInt();
      sc.close();
       for( i=0;i<n;i++){
        halfpyr(i);
      }
     }
}