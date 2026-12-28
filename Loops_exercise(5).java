//write a program which reads a positive number N from the user then indicates if N is prime or not.
// N is a prime number if its divisors are only 1 and N.
import java.util.Scanner;

public class day_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number: ");
        int n = sc.nextInt();
        int sum = 0;
        for(int i = 1; i<= n/2; i++) {
            if( n%i == 0)
            {
                System.out.print(i + " ");
                sum += i;
            }
        }
        System.out.println(sum == 1 ? "\nprime" : "\nnot prime");
    }
}

// Or:-
import java.util.Scanner;

public class day_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number: ");
        int n = sc.nextInt();
        for(int i = 2; i<= n/2; i++) {
            if( n%i == 0)
            {
                System.out.print("Not prime");
                break;
            }
            System.out.println("Prime number");
            break;
        }
    }
}
