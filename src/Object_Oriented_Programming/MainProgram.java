package Object_Oriented_Programming;

public class MainProgram {
    public static void main(String[] args){
        StudentProgram s1 = new StudentProgram();
        for(int i=0;i<s1.student.length;i++){
            System.out.println(s1.student[i].name);
            System.out.println(s1.student[i].age);
            System.out.println(s1.student[i].cgpa);
        }
    }
}
