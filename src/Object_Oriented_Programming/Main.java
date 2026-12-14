package Object_Oriented_Programming;

public class Main {
    public  static void main(String[] args){
        //object is a real world entity .
        //class is a blue-print for creation objects.
        //object hold data called attributes and perform actions called methods.
        //it is a reference object.
        // Objects are accessed through reference variables.

        Car car1=new Car();
        Car car2=new Car();
        /*
        System.out.println(  car.name);
        System.out.println(  car.model);
        System.out.println(  car.year);
        System.out.println(  car.model);
        System.out.println(  car.isRunning);
        car.isRunning=true;
        System.out.println(  car.isRunning);


        car1.start();
        System.out.println(car2.isRunning);
        car2.start();

         */
        car1.name="BMW";
        car2.name="Audi";
        System.out.println(car1.name);
        System.out.println(car2.name);
        car1.start();
        car2.start();


    }
}
