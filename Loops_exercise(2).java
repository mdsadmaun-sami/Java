//Even number:-
public class day_6 {
    public static void main(String[] args) {
        for( int i = 2; i <= 100; i+=2 )
        {
            System.out.print(i + " ");
        }
    }
}

//Using while loop.
public class day_6 {
    public static void main(String[] args) {
        int i = 1;
        while( i <= 100 )
        {
            if( i%2 == 0 )
            {
                System.out.print(i +" ");
            }
            i++;
        }
    }
}

//------------------------------------------------------------------------------------------
// Odd number.
public class day_6 {
    public static void main(String[] args) {
        for( int i = 1; i <= 100; i+=2 )
        {
            System.out.print(i + " ");
        }
    }
}

//Using while loop.
public class day_6 {
    public static void main(String[] args) {
        int i = 1;
        while( i <= 100 )
        {
            if( i%2 != 0 )
            {
                System.out.print(i +" ");
            }
            i++;
        }
    }
}
