package Wrapperclasses;

public class Autoboxing {
    public static void main(String[] args) {
        //java automatically convert primitive value to corresponding wrapper object.
        //java has 8 wrapper classes.
        //Autoboxing.
        //Unboxing.
        int a = 100;
        Integer y = a;
        System.out.println(a);
        System.out.println(a);
        System.out.println(y);

        //unboxing :java automatically convert wrapper object to corresponding primitive value.
        Integer b=500;
        int c=b;
        System.out.println(b);
        System.out.println(c);

    }
}
