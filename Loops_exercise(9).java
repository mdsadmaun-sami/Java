// This program calculates the nth Fibonacci number based on user input. It uses a loop to compute the Fibonacci sequence iteratively, starting with the first two numbers (1 and 1). The result is printed at the end, with a check to return 1 if the result is still 0 (which occurs when n is 1 or 2).
import java.util.Scanner;

public class day_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a positive number: ");
        int n = sc.nextInt();
        int result = 0;
        int v1 = 1;
        int v2 = 1;
        for( int i = 1; i<= n-2; i++)
        {
            result = v1 + v2;
            v1 = v2;
            v2 = result;
        }
        System.out.println("result: " + (result == 0 ? 1 : result));
    }
}
