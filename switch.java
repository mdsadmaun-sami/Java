//Exercise 1:-
public class day_5 {
    public static void main(String[] args) {
        int n = 7;
        switch(n)
        {
            case 10:
                System.out.println("= 10");
                break;
            case 90:
                System.out.println("= 90");
                break;
            case -3:
                System.out.println("= -3");
                break;
            default:
                System.out.println("none of the above!");
        }
    }
}


//Exercise 2:-
import java.util.Scanner;

public class day_5 {
    public static void main(String[] args) {
        System.out.print("Enter a number = ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        switch( n % 2 )
        {
            case 0:
                System.out.println("even");
                break;
            default:                          // case 1 or any number can also be used here
                System.out.println("odd");
        }
    }
}
