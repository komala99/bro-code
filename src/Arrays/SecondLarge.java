package Arrays;

public class SecondLarge {
    public static void main(String[] args){
        //int[] numbers = {10, 5, 20, 8, 20, 15};
        int[] numbers = {10, 10, 10, 5};
        //we need to declare two variables.
        int large = numbers[0];
        int secondLarge = Integer.MIN_VALUE;
       // int large;
        //int secondLarge;
        /*
        if(numbers[0]>numbers[1]){
            large=numbers[0];
            secondLarge=numbers[1];

        }else{
            large=numbers[1];
            secondLarge=numbers[0];
        }

         */


        for(int i=1;i<numbers.length;i++){
            if(numbers[i]>large){
                secondLarge=large;
                large=numbers[i];
            } else if(numbers[i]<large&& numbers[i]>secondLarge){
                secondLarge=numbers[i];

            }
        }
        System.out.println(secondLarge);
    }
}
