package Object_Oriented_Programming;

public class MainPractice {
    public static void main(String[] args){
        //constructor is a special method with in a class to initialize objects.
        //can we pass arguments and set up initial values.
       // Student student1 = new Student("niru",45,9.9);
        //Student student2 = new Student("lop",89,9.6);
        Student student1 = new Student("Komal", 23, 9.5);
        Student student2 = new Student("Rahul", 25);
        Student student3 = new Student("Priya");
      System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student1.cgpa);

        System.out.println(student2.name);
        System.out.println(student2.age);
        System.out.println(student2.cgpa);
        System.out.println(student3.name);
        System.out.println(student3.age);
        System.out.println(student3.cgpa);

        Student[] students = new Student[3];
        students[0] = new Student("Komal", 23, 9.5);
        students[1] = new Student("Rahul", 25, 8.8);
        students[2] = new Student("Priya", 22, 9.2);
        //System.out.println(students[0].name);
        //System.out.println(students[1].name);
        //System.out.println(students[2].name);
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i].name);
        }





    }
}
