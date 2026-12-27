//Exercise 1:-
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

//Exercise 2:-
import java.util.Scanner;

public class day_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number = ");
        int n = sc.nextInt();
        if( n > 10 )
        {
            System.out.println("The Number is greater than 10!");
        }
        else if( n == 10 )
        {
            System.out.println("The Number is equal to 10!");
        }
        else
        {
            System.out.println("The Number is smaller than 10!");
        }
    }
}
