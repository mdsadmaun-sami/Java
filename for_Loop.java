public class day_6 {
    public static void main(String[] args) {
      for( int i = 1; i <= 5; i++)
      {
        System.out.println("Hello " + i);    //iteration = 5
      }
    }
}

// infinite loop

public class day_6 {
    public static void main(String[] args) {
      int i = 1;
      for( ; ; )                               // cause infinite loop
      {
        System.out.println("Hello " + i);    //iteration = infinity
      }
    }
}
