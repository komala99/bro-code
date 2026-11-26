package NestedLoops;

public class NestedLoop {
    public static void main(String[] args){
        //Nested loop is a loop inside another loop.
        //used often with matrices and DS&A.
        //i want to print
        //1
        //1 2
        //1 2 3
        for(int i=1;i<=3;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j + "");
            }
            System.out.println();
        }
    }
}
