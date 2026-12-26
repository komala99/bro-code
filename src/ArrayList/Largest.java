package ArrayList;

import java.util.ArrayList;

public class Largest {
    public static void main(String[] args){
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(45);
        numbers.add(12);
        numbers.add(89);
        numbers.add(34);
        numbers.add(67);
        Integer large=numbers.get(0);
        for(int i=1;i<numbers.size();i++){
            if(numbers.get(i)>large){
                large=numbers.get(i);
            }
        }
        System.out.println("Largest number: "+large);
    }
}
