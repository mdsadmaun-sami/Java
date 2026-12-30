// example N =4
// ****
// ****
// ****
// ****
import java.util.Scanner;
public class day_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter an integer: ");
        int N = sc.nextInt();
        for( int i = 1; i<= N; i++)             // outer loop for rows
        {
            for( int j = 1; j<= N; j++)     // inner loop for columns
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}


// for:
// ****
// *  *
// *  *
// ****

import java.util.Scanner;
public class day_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter an integer: ");
        int N = sc.nextInt();
        for( int i = 1; i<= N; i++)             // outer loop for rows
        {
            if( i == 1 || i == N)                 // for first and last row
            {
                for( int j = 1; j<= N; j++)     // inner loop for columns
                {
                    System.out.print("*");
                }
            }
            else                              // for middle rows
            {
                System.out.print("*");        // first column
                for( int j = 2; j< N; j++)     // inner loop for columns
                {
                    System.out.print(" ");     // spaces in middle columns
                }
                System.out.print("*");         // last column
            }
            System.out.println();
        }
    }
}
