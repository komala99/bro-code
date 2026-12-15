package Static;

public class MainProgram {
    public static void main(String[] args){
        Employee e1=new Employee();
        Employee e2=new Employee();
        e1.name="komal";
        e1.employeeId=23;
        e2.name="kom";
        e2.employeeId=34;
        e1.displayDetails();

        e2.displayDetails();
        Employee.displayCompany();
    }
}
