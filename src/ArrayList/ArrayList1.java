package ArrayList;


import java.util.ArrayList;

public class ArrayList1 {
    public static void main(String[] args){
        ArrayList<Integer> marks=new ArrayList<>();
        marks.add(75);
        marks.add(80);
        marks.add(85);
        marks.add(90);
        marks.add(95);
        //the complete ArrayLis
        System.out.println(marks);
        //the mark at index 2
        System.out.println(marks.get(2));
        //total number of elements
        System.out.println(marks.size());

        //Change the mark at index 1 from 80 to 88
        marks.set(1,88);
      System.out.println(marks);
      //Remove the mark at index 3.
      marks.remove(3);
        System.out.println(marks);
        //Add a new mark 99 at the end
        marks.add(99);
        System.out.println(marks);
        System.out.println(marks.size());


    }


}
