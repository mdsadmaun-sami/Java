//prefered to use this method.
public class Join
{
    public static void main(String[] args)
    {
        System.out.println(4);
        System.out.println(4+5);
        System.out.println(5-4);
        System.out.println(6*8);
        System.out.println(8/5.0);
    }
}

//after JDK25
//prefered not to use this method. but the logic can be used
void main() {
    int a = 10;
    int b = 3;
    IO.println(a + b);   // 13
    IO.println(a - b);   // 7
    IO.println(a * b);   // 30
    IO.println(a / b);   // 3  (দুটো int ভাগ করলে ফলও int, দশমিক কেটে যায়)
    IO.println(a % b);   // 1  (ভাগশেষ)
}
