// This program takes two integers as input, representing the width and height of a rectangle, and prints a rectangle made of asterisks (*) with the specified dimensions.
import java.util.Scanner;

public class day_10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int width = scanner.nextInt();
        int height = scanner.nextInt();

        for (int i = 0; i < height; i++) 
        {
            for (int j = 0; j < width; j++) 
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
