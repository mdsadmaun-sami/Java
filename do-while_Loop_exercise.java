import java.util.Scanner;

public class day_6 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n;
       do {
            System.out.print("enter a number between 1 and 10: ");
            n = sc.nextInt();
       } while ( n < 1 || n > 10 );        //mean's, the programme will continuously execute if the given number is not between 1 and 10.

       System.out.println(n + " is between 1 and 10");
    }
}
