import java.util.Scanner;

public class day_11 {
    // Method declaration
    public static void call(int x, int y) {    //any thing can be named as parameter intead of x and y
        int product = x * y;
        System.out.println(product);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        call(a,b);                     // Call the method with a and b as arguments
    }
}
