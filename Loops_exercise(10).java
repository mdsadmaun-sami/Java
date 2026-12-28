// This program takes a string input from the user and prints each character of the string on a new line.
import java.util.Scanner;

public class day_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a string: ");
        String word = sc.nextLine();
        for( int i = 0; i <= word.length() - 1; i++)
        {
            System.out.print(word.charAt(i)+ " ");
        }
    }
}
