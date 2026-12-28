/*write a program which reads a sequence of integers from the user and stops by displaying "Done" when the sum of these values exceeds 100. */

//with Nested Loop:-

import java.util.Scanner;

public class day_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        while(true) {
            System.out.print("enter a number: ");
            sum = sum + sc.nextInt();
            if(sum > 100)
            break;
        }
        System.out.println("Done: " + sum);
    }
}


//OR:- with only while loop:-

import java.util.Scanner;

public class day_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        while(sum <= 100) {
            System.out.print("enter a number: ");
            sum = sum + sc.nextInt();
        }
        System.out.println("Done: " + sum);
    }
}


//OR:- with do while Loop:

import java.util.Scanner;

public class day_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        do {
            System.out.print("enter a number: ");
            sum = sum + sc.nextInt();
        } while(sum <= 100);
        System.out.println("Done: " + sum);
    }
}

//OR:- with for Loop:
import java.util.Scanner;
public class day_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        for( ; sum <= 100; ) {
            System.out.print("enter a number: ");
            sum = sum + sc.nextInt();
        }
        System.out.println("Done: " + sum);
    }
}
