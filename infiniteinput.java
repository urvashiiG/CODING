//Write a program to enter the numbers till the user wants and at the end it should display the count of positive, negative and zeros entered. 
import java.util.*;
public class infiniteinput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int positive = 0, negative = 0, zero = 0;
        while (true) {
            int n = sc.nextInt();
            if (n > 0) {
                positive++;
            } else if (n < 0) {
                negative++;
            } else {
                zero++;
            }
            System.out.println("Do you want to enter more number?? yes/no");
            sc.nextLine(); // consume the leftover newline
            String choice = sc.nextLine();
            if (choice.equals("no")) {
                break;
            }
        }
        sc.close();
        System.out.println("Positive numbers: " + positive);
        System.out.println("Negative numbers: " + negative);
        System.out.println("Zeros: " + zero);
    }
}
