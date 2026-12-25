import java.util.Scanner;

public class day_3 {
    public static void main(String[] args) {
        String s1 ="md. sad maun sami";
        System.out.println(s1.toUpperCase());       // convert to upper case
        s1 = "MD. SAD MAUN SAMI ";                  // convert to upper case
        System.out.println(s1.toLowerCase());       // convert to lower case
        System.out.println(s1.length());            // length of string
        System.out.println(s1.charAt(1));           // character at index 1
        System.out.println(s1.indexOf('D'));        // index of character 'D'
        System.out.println(s1.concat("Samphony"));  // concatenate string (add another string to the end of the string)
    }
}
