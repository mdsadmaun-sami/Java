//Basic :-
public class day_5 {
    public static void main(String[] args) {
        int i = 1;
        while(i <= 10)
        {
            System.out.println(i + "." + " Hello!");    // Print the message with the current value of i
            i++;    // Increment the counter to avoid infinite loop
        }
    }
}


// Exercise :-
import java.util.Scanner;

public class day_5 {
    public static void main(String[] args) {
       System.out.print("Enter a number between 1 and 10: ");
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       
       while( n < 1 || n > 10 )         // while n is less than 1 or greater than 10
       {
        System.out.println(n + " is not between 1 and 10. Try again:");
        n = sc.nextInt();
       }
       System.out.println(n + " is between 1 and 10. Thanks!");
    }
}
