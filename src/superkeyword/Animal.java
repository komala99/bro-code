package superkeyword;
//When a child class declares a variable with the same name
// as its parent class, the child variable hides the parent
// variable when accessed by that name in the child class.
public class Animal {
    String name="komal";

    void eat(){
        System.out.println("Animal is eating");
    }
}
class Dog extends Animal{
    String name="nidhi";
    void display(){
        System.out.println(name);
        System.out.println(super.name);
        eat();
        super.eat();
    }
    void eat(){
        System.out.println("Dog is eating");
    }
}
