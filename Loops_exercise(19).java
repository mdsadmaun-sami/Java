// This program prints a 2x3 matrix with numbers from 1 to 3 in each row.
public class day_10 {
    public static void main(String[] args) {
        int rows = 2;
        int cols = 3;
        for (int i = 0; i < rows; i++) {
            for (int j = 1; j <= cols; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
