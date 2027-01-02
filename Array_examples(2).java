//the following program demonstrates the use of an anonymous array in Java
import java.util.Scanner;

public class day_11 {
    
    public static void main(String[] args) {  // Main method
        int[] numbers = getNumbers();
        for( int i = 0; i < numbers.length; i++)
        {
            System.out.print(numbers[i] + " ");
        }
    }
    public static int[] getNumbers() {    // Method that returns an array of integers
        return new int[] { 1,2,3,4,5};    //annonymous array that is returned
    }
}
