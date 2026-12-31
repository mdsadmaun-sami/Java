import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Calculator App");
        Scanner sc = new Scanner(System.in);

        double n1 = sc.nextDouble();
        System.out.println("First number: " + n1);

        double n2 = sc.nextDouble();
        System.out.println("Second number: " + n2);

        System.out.println("Sum: " + (n1 + n2));
        System.out.println("Difference: " + (n1 - n2));
        System.out.println("Product: " + (n1 * n2));
        System.out.println("Quotient: " + (n1 / n2));
    }
}
