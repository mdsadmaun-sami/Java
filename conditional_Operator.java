//Example  1:-

public class day_5 {
    public static void main(String[] args) {
        int a = 10;
        int b = 15;
        int max = a > b ? a : b;
        System.out.print("max = " + max);
    }
}

//Example  2:-

import java.util.Scanner;

public class day_5 {
    public static void main(String[] args) {
        String password = "sami12345";
        System.out.print("Enter password:- ");
        Scanner sc = new Scanner(System.in);
        String pass = sc.next();
        System.out.print( password == pass ? "Login successful!" : "Wrong password! try again");
    }
}

//Example  3:-

public class day_5 {
    public static void main(String[] args) {
        String name = "sami";
        System.out.println( name.isEmpty() ? "The name is not valid" : name );
    }
}

//Example  4:-

public class day_5 {
    public static void main(String[] args) {
        String name = "";
        System.out.println( name.isEmpty() ? "The name is not valid" : name );
    }
}
