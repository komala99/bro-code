package MethodOverloading;

public class Practice {
    static  String display(String name1){
        return name1;
    }
    static String display(String name1,String name2){
        return name1 +" "+name2;
    }
    public static void main(String[] args){
        System.out.println(display("kop"));
        System.out.println(display("lo","roy"));

    }
}
