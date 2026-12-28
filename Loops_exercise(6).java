//write a program which reads a sequence of positive integers. the program stops when the user fills a negative value. Show the max and min of these numbers.
import java.util.Scanner;

public class day_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int max = n;
        int min = n;

        if(n >= 0)
        {
            while(true) {
                n = sc.nextInt();
                if(n<0)
                {   
                    break;
                }
                max = n > max ? n : max;    // if statement can be used
                min = n < min ? n : min;    // if statement can be used
            }
            System.out.println("min= " + min + ", max= " + max);
        }
        else
        {
            System.out.println("No positive integers were entered.");
        }
    }
}
