package Wrapperclasses;

public class WrapperClass {
    public static void main(String[] args){
        String marks="85";
        String bonus="10";

        int result1=Integer.parseInt(marks);
        int result2=Integer.parseInt(bonus);

        Integer c1=Integer.valueOf(result1);
        Integer c2=Integer.valueOf(result2);
        int total = result1 + result2;
//Autoboxing
        Integer total1=total;
        //Unboxing
        int a=total1;


        System.out.println(marks);
        System.out.println(bonus);
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(total1);
        System.out.println(total);
        System.out.println(a);
        System.out.println(c1);
        System.out.println(c2);
    }
}
