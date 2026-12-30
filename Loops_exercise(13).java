// write a program that reads a positive integer N and displays the following pattern:
// example for N = 5:
//    *
//   **
//  ***
// ****
//*****
import java.util.Scanner;
public class day_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter an integer: ");
        int N = sc.nextInt();
        for( int i = 1; i<= N; i++)             // outer loop for rows
        {
            for(int j = 1; j<= N-i; j++)        // inner loop for spaces
            {
                System.out.print(" ");
            }
            for(int k = 1; k<= i; k++)          // inner loop for stars
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

//for piramid pattern:

import java.util.Scanner;
public class day_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter an integer: ");
        int N = sc.nextInt();
        for( int i = 1; i<= N; i++)             // outer loop for rows
        {
            for(int j = 1; j<= N-i; j++)        // inner loop for spaces
            {
                System.out.print(" ");
            }
            for(int k = 1; k<= 2*i-1; k++)          // inner loop for stars
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
