//Create a program that checks if someone can ride a rollercoaster. The requirements are:

//Must be at least 12 years old
//Must be taller than 150cm
//If they meet both requirements but are under 15, they need adult supervision

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age = scanner.nextInt();
        int height = scanner.nextInt();
        boolean hasAdult = scanner.nextBoolean();
        
        if (age < 12) {
            System.out.println("Sorry, you're too young");
        } else if (height <= 150) {
            System.out.println("Sorry, you're not tall enough");
        } else if (age < 15 && !hasAdult) {
            System.out.println("Sorry, you need an adult with you");
        } else if (age < 15 && hasAdult) {
            System.out.println("You can ride with adult supervision!");
        } else {
            System.out.println("You can ride by yourself!");
        }
    }
}
