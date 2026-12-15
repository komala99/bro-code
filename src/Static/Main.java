package Static;

public class Main {
    public static void main(String[] args){

        Friend fd1=new Friend("kom",23);
        Friend fd2=new Friend("nidhi",24);

        System.out.println(fd1.name);
        System.out.println(fd1.age);
        System.out.println(fd2.name);
        System.out.println(fd2.age);
        Friend.collageName = "Bangalore University";

        System.out.println(Friend.collageName);
    }
}
