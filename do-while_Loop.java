//while :- check's condition then execute.
//do while :- execute then check condition.

public class day_5 {
    public static void main(String[] args) {
       int i = 1;
       do {
        System.out.println("hello " + i);
        i++;
       } while(i<=3);
    }
}


// while vs do while

//do while.
public class day_5 {
    public static void main(String[] args) {
       int i = 100;
       do {                                       //execute's first.
        System.out.println("hello " + i);
        i++;
       } while(i<=3);                             // checking last. iteration will be 1 times.
    }
}

//while.
public class day_5 {
    public static void main(String[] args) {
       int i = 100;                               // will get no output cause the condition only take's upto 5 for i.
       while ( i <= 5 )                           // checking first.
       {
        System.out.println("hello " + i);         // execute's last. Iteration will be zero(0) times.
       }
    }
}
