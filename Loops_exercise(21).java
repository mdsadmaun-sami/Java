// This program reads an integer n from the input, then reads n integers and calculates their sum. Finally, it prints the sum to the output.
import java.util.Scanner;

public class day_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long sum = 0;

        for (int i = 0; i < n; i++) {
            sum += sc.nextInt();
        }
        System.out.println(sum);
    }
}
