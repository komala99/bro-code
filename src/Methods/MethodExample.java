package Methods;

public class MethodExample {
    static void display(){
        //static-class level method
        //void -return type doesn't return value
        //display-method name
        //()-receives input [parameters]
        System.out.println("Hello welcome.");
        System.out.println("Never give up.");
        System.out.println("Be consistent.");
    }

    static void student(String name,int id){
        //name and id are parameters
        System.out.println(name);
        System.out.println(id);
    }
    public static void main(String[] args){
        //method is a reusable block of code executes when it called ().
        display();//method call
        student("jay",90);//jay and 90 are parameters


    }
}
