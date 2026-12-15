    package Object_Oriented_Programming;

    public class Student {
        /*
        String name="kom";
        int age=23;
        double gpa;
        boolean isEnrolled;

         */
        String name;
        int age;
        double cgpa;
        int[] numbers = {10, 20, 30};

        Student(String name, int age, double cgpa) {
            System.out.println("A student object was created!");

            this.name = name;
            this.age = age;
            this.cgpa = cgpa;
        }
        Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        Student(String name) {
            this.name = name;
        }
    }
