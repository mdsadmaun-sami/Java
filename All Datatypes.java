//prefered not to use this method. use public class Main() method.
void main() {
    String name = "Rahim";
    int age = 20;
    double height = 5.7;
    char grade = 'A';
    boolean isStudent = true;

    IO.println(name);
    IO.println(age);
    IO.println(height);
    IO.println(grade);
    IO.println(isStudent);

    age = 21;               // বাক্সের মান বদলানো
    IO.println(age);
}

//or

void main()
{
    double num1 = 5.4;
    int num2 = 6;
    IO.println("sum = " + (num1 + num2));
    IO.println("minus = " + (num1 - num2));
    IO.println("mul = " + (num1 * num2));
    IO.println("div = " + (num1 / num2));
}
