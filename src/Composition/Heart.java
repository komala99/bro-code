package Composition;

public class Heart {
    double heartRate;
    Heart(){
        heartRate=72;
    }

}
class Human{
    Heart h;
    Human(){
        h=new Heart();
    }
    void display(){
        System.out.println("Heart Rate is: "+h.heartRate);
    }

}
