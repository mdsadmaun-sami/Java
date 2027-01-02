//example of an array of integers:
import java.util.Scanner;

public class day_11 {
    
    public static void main(String[] args) {  // Main method
        int[] numbers = new int[5];          // Create an array of integers with a size of 5
        numbers[0] = 5;                     // Assign the value 5 to the first element of the array
        numbers[1] = 10;                    // Assign the value 10 to the second element of the array
        numbers[2] = 3;                     // Assign the value 3 to the third element of the array
        numbers[4] = 7;                     // Assign the value 7 to the fifth element of the array
        System.out.println(numbers[3]);      // Print the fourth element of the array, value is 0 because it was not assigned any value
    }
}

//example of an array of doubles:
import java.util.Scanner;

public class day_11 {
    
    public static void main(String[] args) {  // Main method
        double[] numbers = {1.2,2.3,3.4,3.5};  // Create an array of doubles and initialize it with values
        for(int i = 0; i < numbers.length; i++)  // Loop through the array and print each element
        {
            System.out.print(numbers[i] + " ");  // Print each element of the array followed by a space
        }
    }
}


//example of an array of integers with user input:
import java.util.Scanner;

public class day_11 {
    
    public static void main(String[] args) {  // Main method
        int[] numbers = new int[20];          // Create an array of integers with a size of 20
        Scanner scanner = new Scanner(System.in); // Create a Scanner object to read input from the user
        System.out.println("Enter 20 integers:");
        for(int i = 0; i < 20; i++) {
            numbers[i] = scanner.nextInt();
        }
        System.out.println("The numbers you entered are:");
        for(int i = 0; i < 20; i++) {
            System.out.print(numbers[i] + " ");
        }
    }
}
