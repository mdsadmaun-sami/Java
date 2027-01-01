//passing arguments to methods
import java.util.Scanner;

public class day_10 {
    public static void main(String[] args) {
        System.out.println(sum(1,2));
    }
    public static int sum(int x,int y) {
        return x + y;
    }
}

example 2: passing arguments to methods
import java.util.Scanner;

public class day_10 {
    public static void main(String[] args) {
        int x = 1;                              //int x = 1; is a local variable, it will be destroyed after the main method is executed
        increament(x);                          //increament(x) is a method call, it will pass the value of x to the method
        System.out.println(x);
    }
    public static int increament(int x) {       //increament(int x) is a method, it will take an integer value as a parameter and return an integer value
        x++;
        System.out.println(x);                  //it will print the value of x after incrementing it by 1
        return x;                   //int,string double type always needs a return type method
    }
}
