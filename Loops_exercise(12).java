// write a program that reads a positive integer N from the user and displays the following:
// 1
// 22
// 333
// 4444
// ..
// NNNNNN...N
import java.util.Scanner;
public class day_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter an integer: ");
        int N = sc.nextInt();
        for( int i = 1; i<= N; i++)
        {
            for(int j = 1; j<= i; j++)
            {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}
