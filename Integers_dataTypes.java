public class day_3 {
    public static void main(String[] args) {
        byte b1 = 5;                        //-128 to 127
        short s1 = 9;                       //-32,768 to 32,767
        int i1 = 99;                        //-2,147,483,648 to 2,147,483,647
        long l1 = 999999999999999999L;      // long literal must end with 'L'
        long l2 = 999999999999999999L;      // long literal can also end with 'L' but it's not recommended
        long l3 = 999;                      // long literal can also be assigned without 'L' if the value is within the range of int
        float f1 = 5.99f;                   // float literal must end with 'f'
        double d1 = 19.99;                  // double literal is the default for decimal numbers

        System.out.println("byte: " + b1);
        System.out.println("short: " + s1);
        System.out.println("int: " + i1);
        System.out.println("long: " + l1);
        System.out.println("long: " + l2);
        System.out.println("long: " + l3);
        System.out.println("float: " + f1);
        System.out.println("double: " + d1);

        // b1 = s1; >>>>>> This will cause a compilation error because short cannot be assigned to byte without casting
        s1 = b1;
        System.out.println(b1);
        System.out.println(s1);
    }
}
