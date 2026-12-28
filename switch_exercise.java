// Winter: December (12), January (1), February (2)
// Spring: March (3), April (4), May (5)
// Summer: June (6), July (7), August (8)
// Autumn: September (9), October (10), November (11)
// For any other month number, print "Invalid month".
import java.util.Scanner;

public class day_7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int month = scanner.nextInt();
        String season = "";
        
        switch (month)
        {
            case 12:
            case 1:
            case 2:
            season = "Winter";
            break;

            case 3:
            case 4:
            case 5:
            season = "Spring";
            break;

            case 6:
            case 7:
            case 8:
            season = "Summer";
            break;

            case 9:
            case 10:
            case 11:
            season = "Autumn";
            break;

            default:
            System.out.println("Invalid month");
        }
        System.out.println(season);
    }
}
