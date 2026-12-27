import java.util.Scanner;

public class day_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer = ");
        int a = sc.nextInt();
        if( a % 2 == 0 )
        {
            System.out.println("The integer is even Number!");
        }
        if( a % 2 != 0 )              // also if( a % 2 == 1 ) can be used
        {
            System.out.println("The integer is odd Number!");
        }
    }
}
