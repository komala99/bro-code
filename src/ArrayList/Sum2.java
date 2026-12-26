package ArrayList;

import java.util.ArrayList;

public class Sum2 {
    public static void main(String[] args){
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        int sum=0;
        for(Integer num:numbers){
            sum+=num;
        }
        System.out.println("Total sum: "+sum);
    }
}
