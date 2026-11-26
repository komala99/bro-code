package VariableScope;

public class VariableScope {
    //class level
    static int x=3;



    public static void main(String[] args){
        //variable scope-where a variable can be accessed.
        //two levels
        //local and class level


        //local scope[variable accessed with in main]
        //we can have same variable name in different methods
        //int x=20;//local variable
     //  System.out.println(x);
        display();

    }
    static void display(){
       // int x=23;//local variable
        System.out.println(x);
    }
}
