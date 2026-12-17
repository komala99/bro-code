package Interface;

  interface Animal {//declares interface
      void sound();//abstract method
}
class Dog implements Animal{//implemented the interface. using implements keyword
      @Override//Indicates that you're implementing the inherited method.
    public void sound(){
          System.out.println("Barks");
      }
}
