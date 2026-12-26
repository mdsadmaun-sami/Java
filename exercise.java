//Exercise 1:-

import java.util.Scanner;

public class day_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);     // Create a Scanner object to read input from the console

        System.out.print("Enter your favourite integer: ");
        int i1 = sc.nextInt();              // Read an integer input from the user
        System.out.println( i1 + " is my favourite integer too!");
    }
}


//Exercise 2:-

import java.util.Scanner;

public class day_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);     // Create a Scanner object to read input from the console

        System.out.println("Enter your Name and Age: ");
        String name = sc.nextLine();             // Read the user's name from the console
        double age = sc.nextDouble();            // Read the user's age from the console
        System.out.println( name + "! you are "+ age + " years old!");      
    }
}
