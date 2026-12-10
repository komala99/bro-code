package ArrayPractice;

import java.util.Arrays;

public class KthValue{
    public static void main(String[] args){
        //int[] numbers = {12, 45, 7, 89, 23, 56};
        int[] numbers = {10, 30, 20, 50, 40};
        Arrays.sort(numbers);
        int k = 2;
        int index=numbers.length-k;
        int kthLarge=numbers[index];
        System.out.println(kthLarge);






    }



}
