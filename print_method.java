// New line will be executed 
public class Main {
	public static void main ( String[] args ) {
	system.out.println(“ Hello world”);
	}
}

//no new line
public class Main {
	public static void main ( String[] args ) {
	system.out.print(“ Hello world”);
	}
}

//After JDK25
void main()
{
    String name = IO.readln("whats your name?\n");   //asking name like scanf
    IO.println("Hello " + name);                     // printing hello name
}
