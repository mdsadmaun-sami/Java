//method to calculate the sum of numbers from 1 to 1000
import java.util.Scanner;

public class day_11 {
    public static void printSum() {
        int sum = 0;
        for (int i = 1; i <= 1000; i++) {   // Loop from 1 to 1000
            sum += i;
        }
        System.out.println(sum);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int times = scanner.nextInt();

        for (int i = 0; i < times; i++) {
            printSum();                      // Call the method multiple times based on user input
        }
    }
}
