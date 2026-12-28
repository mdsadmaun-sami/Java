//write a program which displays the sum of digits of an integer read from the user.
import java.util.Scanner;

public class day_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        while( n > 0 )
        {
            sum += n % 10;
            n /= 10;
        }
        System.out.println("sum:- " + sum);
    }
}
