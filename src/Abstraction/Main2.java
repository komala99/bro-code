package Abstraction;

public class Main2 {
    public static void main(String[] args){
        Circle c=new Circle(3.4);
        Rectangle r=new Rectangle(2,6);
        c.displayMessage();
        c.calculateArea();
        r.displayMessage();
        r.calculateArea();
    }
}
