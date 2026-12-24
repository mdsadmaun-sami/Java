// Error for changing the constant variable

public class day_2
{
    public static void main(String[] args)  
    {
        final String hi= "Hello, World!";    // hi is a constant variable
        hi = "Hello sami!";                 // This line will cause a compilation error because hi is declared as final and cannot be reassigned.
        System.out.println(hi);            // This line will not be executed due to the compilation error above.
    }
}


// Fixed code:-

public class day_2
{
    public static void main(String[] args)  
    {
        final String hi;
        hi = "Hello sami!";            // final variable must be initialized only once
        System.out.println(hi);
    }
}

// more:-

public class day_2
{
    public static void main(String[] args)  
    {
        final String hi= "Hello, World!";
        System.out.println(hi);
    }
}
