// This program demonstrates the use of the 'continue' statement in a loop. It will print numbers from 3 to 8, skipping the number 5.
public class day_10 {
    public static void main(String[] args) {
        for (int i = 3; i < 9; i++) {
        if (i == 5) {
            continue;
        }
        System.out.println(i);
        }
    }
}
