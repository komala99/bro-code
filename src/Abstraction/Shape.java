package Abstraction;

public abstract  class Shape {
    abstract void calculateArea();
    void displayMessage(){
        System.out.println("Calculating the area of the shape...");
    }
}
class Circle extends Shape{
double radius;
Circle(double radius){
    this.radius=radius;
}
@Override
    void calculateArea(){
    double area=Math.PI*Math.pow(radius,2);
    System.out.println("Area of the circle is: "+area);
}
}
class Rectangle extends Shape{
int length;
int width;
Rectangle(int length,int width){
    this.length=length;
    this.width=width;
}
@Override
    void calculateArea(){
    int area=length*width;
    System.out.println("Area of the rectangle: "+area);
}
}
