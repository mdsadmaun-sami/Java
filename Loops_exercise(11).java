// write a program which displays the reverse of a string entered by the user
import java.util.Scanner;
public class day_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a string: ");
        String word = sc.nextLine();
        System.out.print("reverse of the string is: ");
        for( int i = word.length() - 1; i >= 0; i--)
        {
            System.out.print(word.charAt(i));
        }
    }
}
