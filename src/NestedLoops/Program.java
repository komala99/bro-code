package NestedLoops;

import java.util.Scanner;

public class Program {
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);
        int row;
        int column;
        char symbol;

        System.out.println("Enter row value :");
        row=sc.nextInt();
        System.out.println("Enter column value :");
        column=sc.nextInt();
        System.out.println("Enter symbol :");
        symbol=sc.next().charAt(0);

        for(int i=1;i<=row;i++){ //outer loop
            for(int j=1;j<=column;j++){
                //inner loop
                System.out.print(symbol);
            }
            System.out.println();

        }



    }
}
