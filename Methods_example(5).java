// Java program to print all prime numbers between two numbers
import java.util.Scanner;

public class day_11 {
    
    public static void main(String[] args) {  // Main method
        printPrimeBetween(1,50);              // Call the function to print prime numbers between 1 and 50
    }

    public static boolean isPrime(int n) {    // Function to check if a number is prime
        for(int i = 2; i <= n/2; i++)         // Loop from 2 to n/2
        {
            if(n % i == 0)                    // Check if n is divisible by i
            {
                return false;
            }
        }
        return true;
    }

    public static void printPrimeBetween(int start, int end) {   // Function to print prime numbers between two numbers
        for(int i = start; i <= end; i++)
        {
            if(isPrime(i))                   // Check if the number is prime
            {
                System.out.print(i + " ");
            }
        }
    }
}
