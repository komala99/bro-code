package Object_Oriented_Programming;

public class StudentProgram {
    Student[] student=new Student[3];
    String name;
    int age;



    StudentProgram(){
       this.student[0]= new Student("Komal", 23, 9.5);
        this.student[1]= new Student("triva", 13, 8.5);
        this.student[2]= new Student("deepa", 24, 7.5);


    }
}
