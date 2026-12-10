package Varags;

public class Varargs {
    public static void main(String[] args){
        //varargs =variable length arguments.
        //It allows a method to accept zero or multiple arguments.
        //Syntax
        // return-type methodName(datatype... parameter name){}
        //... represents varargs.
        //we need varargs because it reduces need of method overloading.
        //	Java represents the varargs parameter as an array.
        //Varargs must be the last parameter.
        //A method cannot declare multiple varargs parameters.
        add(10,20,30);
        System.out.println(add(2.3,4.5,6.7,9.8));
        add();


    }
    static void add(int...  numbers){
        for(int number:numbers){
            System.out.println(number);
        }
    }

    static double add(double... numbers){

        double sum=0;
        for(int i=0;i<numbers.length;i++){
            sum+=numbers[i];
        }
        return sum;
    }
}
