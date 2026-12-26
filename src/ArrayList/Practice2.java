package ArrayList;

import java.util.ArrayList;

public class Practice2 {
    public static void main(String[] args){
        ArrayList<Integer> numbers = new ArrayList<>();
//Java also provides an enhanced for loop (for-each loop) to traverse an ArrayList.
        //Integer number
        //variable that receives each element
        //Each iteration assigns the next element to number
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        for(Integer num:numbers){
            System.out.println(num);
        }
    }
}
