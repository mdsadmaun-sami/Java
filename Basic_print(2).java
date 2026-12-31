import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age = scanner.nextInt();
        age = 120 - age;
        System.out.println( age + " years till 120");
    }
}
