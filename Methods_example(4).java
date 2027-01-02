import java.util.Scanner;

public class day_11 {
    // Method declaration
    public static void details(String name , int age) {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        int age = scanner.nextInt();
        details(name,age);
    }
}


//compact format :- but has so limitations...upper one is suitable 

import java.util.Scanner;

public class day_11 {
    // Method declaration
    public static String details() {
        return new Scanner(System.in).nextLine() +  " " + new Scanner(System.in).nextInt();
    }
    
    public static void main(String[] args) {
        System.out.println(details());
    }
}
