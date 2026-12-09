package Arrays;

import java.util.Scanner;

public class ArrayUserInput {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        String[] names;
        System.out.println("Enter the size :");
        int size=sc.nextInt();
        sc.nextLine();
        names=new String[size];
        //empty array with 3 elements.


        for(int i=0;i< names.length;i++){
            System.out.println("Enter a name :");
            names[i]=sc.nextLine();
        }
        for(String name:names){
            System.out.println(name);
        }

        sc.close();



    }
}
