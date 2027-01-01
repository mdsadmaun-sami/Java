// Write a program that gets one input, double number.
// Use a while loop to divide the input by 2 as long as the number is bigger or equal to 3.5.

import java.util.Scanner;

public class day_10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double n = scanner.nextDouble();
        while(n >= 3.5) {
            n = n/2;
        }
        System.out.println(n);
        scanner.close();
    }
}
