package Arrays;
import java.util.Arrays;

public class ArraySort {
    public static void main(String[] args){
        int[] numbers = {45, 12, 89, 23, 5};

        Arrays.sort(numbers);

        for(int number:numbers){
            System.out.println(number);
        }
    }
}

