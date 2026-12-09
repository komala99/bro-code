package Arrays;

public class ArrayMaximum {
    public static void main(String[] args){
        int[] numbers = {45, 12, 89, 23, 5, 100, 67};
        int max=numbers[0];

        for(int i=1;i<numbers.length;i++){
            if(numbers[i]>max){
                max=numbers[i];

            }

        }
        System.out.println("Maximum element:"+max);
    }
}
