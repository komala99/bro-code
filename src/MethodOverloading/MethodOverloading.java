package MethodOverloading;

public class MethodOverloading {
    static void display(int n){
        System.out.println(n);
    }
    static void display(double n){
        System.out.println(n);
    }
    static void display(String name){
        System.out.println(name);
    }
    public static void main(String[] args){

        //method overloading - method having same name and different parameters.
        display(23);
        display("lop");
        display(4.5);


    }
}
