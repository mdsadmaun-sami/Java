import java.util.Scanner;

public class day_9 {
    public static void main(String[] args) {
        System.out.print("numbers= ");
        System.out.print(sum(1,2));
        System.out.print(" are mine");
    }
    public static int sum(int x,int y) {
    return x + y;
    }
}

import java.util.Scanner;

public class day_9 {
    public static void main(String[] args) {       // This is the main method where the program execution starts
        System.out.print("numbers= ");
        System.out.print(sum(1,2) + sum(3,4));
        System.out.print(" are mine");
    }
    public static int sum(int x,int y) {          // This method takes two integers as parameters and returns their sum
    return x + y;
    }
}
