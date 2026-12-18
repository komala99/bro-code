package GettersAndSetter;

public class Employee {
   private String name;
   private  int age;
   private  double salary;

   public void setName(String name){
       this.name=name;
    }

    public void setAge(int age){
       if(age>0) {
           this.age = age;
       }else{
           System.out.println("Invalid Age");
       }
    }
    public void setSalary(double salary){
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary");
        }
    }
    public String getName(){
       return name;
    }
    public int getAge(){
        return age;
    }
    public double getSalary(){
       return   salary;

    }


}
