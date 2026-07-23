import java.util.*;
public class stringBuilder {
    public static void main(String args[]) {
       StringBuilder sb=new StringBuilder("Tony"); 
       System.out.println(sb);

       System.out.println(sb.charAt(0));
         sb.setCharAt(0,'P');
         System.out.println(sb);
           sb.insert(0,'s');
            System.out.println(sb);
            sb.insert(3,'n');
            System.out.println(sb);
            sb.delete(0,1);
            System.out.println(sb);
            sb.append("Tale");
            System.out.println(sb);
            System.out.println(sb.length());
            System.out.println(sb.reverse()); 
            for(int i=0;i<sb.length()/2;i++)
        {
            int front=i;
            int back=sb.length()-1-i;
           char frontChar=sb.charAt(front);
              char backChar=sb.charAt(back);
              sb.setCharAt(front,backChar);
              sb.setCharAt(back,frontChar);
    
        }
        System.out.println(sb);
        sc.close();
}
}