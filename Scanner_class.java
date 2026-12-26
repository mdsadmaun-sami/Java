import java.util.Scanner;

public class day_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);     // Create a Scanner object to read input from the console

        // below is the preferred way to read the input from the user is to store the value in a variable and then print it in the next line.

        String name = sc.nextLine();        // Read a string input from the user ( there is no nextChar() method in Scanner class)
        int i1 = sc.nextInt();              // Read an integer input from the user
        double d1 = sc.nextDouble();        // Read a double input from the user
        float f1 = sc.nextFloat();          // Read a float input from the user
        byte b1 = sc.nextByte();            // Read a byte input from the user
        short s1 = sc.nextShort();          // Read a short input from the user
        long l1 = sc.nextLong();            // Read a long input from the user
        boolean B1 = sc.nextBoolean();      // Read a boolean input from the user

        // also wr can read by the below way but we have to print the value of the variable in the next line.
        // its not a good practice to read the input in this way because we are not storing the value in any variable.

        System.out.println(sc.nextLine());        // Read a string input from the user
        System.out.println(sc.nextInt());         // Read an integer input from the user
        System.out.println(sc.nextDouble());      // Read a double input from the user
        System.out.println(sc.nextFloat());       // Read a float input from the user
        System.out.println(sc.nextByte());        // Read a byte input from the user
        System.out.println(sc.nextShort());       // Read a short input from the user
        System.out.println(sc.nextLong());        // Read a long input from the user
        System.out.println(sc.nextBoolean());     // Read a boolean input from the user
    }
}
