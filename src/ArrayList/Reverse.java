package ArrayList;

import java.util.ArrayList;

public class Reverse {
public static void main(String[] args){
    ArrayList<Integer> numbers = new ArrayList<>();

    numbers.add(10);
    numbers.add(20);
    numbers.add(30);
    numbers.add(40);
    numbers.add(50);
    //Print the elements in reverse order
    for(int i=numbers.size()-1;i>=0;i--){
        System.out.println(numbers.get(i));
    }
}
}
