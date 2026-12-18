package GettersAndSetter;

public class Main {


    public static void main(String[] args){
      Employee e=new Employee();
      e.setName("komal");
      e.setAge(23);
        e.setAge(-23);
      e.setSalary(5000000);
        e.setSalary(-5000);
      System.out.println(e.getName());
      System.out.println(e.getAge());
      System.out.println(e.getSalary());

  }

}
