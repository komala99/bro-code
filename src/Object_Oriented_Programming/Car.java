package Object_Oriented_Programming;

public class Car {
    //instance variables
    String name="Ford";
    String model="mustang";
    int year=2027;
    double price=45678;
    boolean isRunning=false;

    void start(){
        isRunning=true;
        System.out.println(isRunning);
        /*
        System.out.println("Your car model: " + model);
        System.out.println("Your car year: " + year);
        System.out.println("Your car price: " + price);

         */
    }

    void stop() {
        isRunning = false;
        System.out.println("You stopped the engine.");
    }
}
