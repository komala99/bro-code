package Methods;

import java.awt.*;

public class MethodPractice {

    static int display(){
        return 100;
    }
    static double square(int n){
        return n*n;
    }
    static String names(String firstName,String lastName){
        return firstName + " "+ lastName;
    }

    static boolean ageCheck(int age){
        if(age>0){
            return true;
        }else {
            return false;
        }
    }
    public static void main(String[] args){
        //method have capability to return.
        //return keyword return a value after a method ends , where a method called
        System.out.println(display());
        System.out.println(square(3));
        System.out.println(names("lop","p"));
        System.out.println(ageCheck(23));
    }
}
