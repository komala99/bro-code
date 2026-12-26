package ArrayList;

import java.util.ArrayList;

public class Count {
    public static void main(String[] args){
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(15);
        numbers.add(22);
        numbers.add(33);
        numbers.add(40);
        numbers.add(55);
        int evenCount=0;
        int oddCount=0;
        /*

        for(int i=0;i<numbers.size();i++){
            if(numbers.get(i)%2==0){
                evenCount++;
            }else {
                oddCount++;
            }
        }

         */
        for(Integer num:numbers){
            if(num%2==0){
                evenCount++;
            }else {
                oddCount++;
            }
        }
        System.out.println("Even numbers: "+evenCount);
        System.out.println("Odd numbers: "+oddCount);

    }
}
