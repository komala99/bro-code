package Static;

public class Employee {
    String name;
    int employeeId;
    static String company="Google";

    void displayDetails(){
        System.out.println("Employee name: "+name);
        System.out.println("Employee id: "+employeeId);
        System.out.println("Employee company: "+company);
    }
    static void displayCompany(){
        System.out.println("Employee company: "+company);
    }
}
