import java.util.*;
class calculator
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number:");
        int n1=sc.nextInt();
        System.out.println("Enter second number:");
        int n2=sc.nextInt();
        System.out.println("Enter operation (+, -, *, /):");
        char op=sc.next().charAt(0);
        int result=0;
        switch(op)
        {
            case '+':
                result=n1+n2;
                break;
            case '-':
                result=n1-n2;
                break;
            case '*':
                result=n1*n2;
                break;
            case '/':
                if(n2!=0)
                    result=n1/n2;
                else
                    System.out.println("Division by zero error");
                break;
            default:
                System.out.println("Invalid operation");
        }
        System.out.println("Result: "+result);
        sc.close();
    }
}