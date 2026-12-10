package ArrayPractice;

public class SecondLarge {
    public static void main(String[] args){
       // int[] numbers = {10, 10, 8, 8, 5};
        //int[] numbers = {12, 45, 7, 89, 23, 56};
        //int[] numbers = {10, 10, 8, 8, 5};
       // int[] numbers={7, 7, 7, 7};
       // int[] numbers={-10, -5, -20, -3, -15};
        //int[] numbers = {Integer.MIN_VALUE, 5, 10};
        int[] numbers = {Integer.MIN_VALUE, 5};
        boolean foundSecond = false;
        int large=Integer.MIN_VALUE;
        int secondLarge=Integer.MIN_VALUE;

        for(int i=0;i<numbers.length;i++){

            if(numbers[i]>large){
                secondLarge=large;
                large=numbers[i];
                foundSecond=true;
            }else if(numbers[i]<large&& numbers[i]>secondLarge){
                secondLarge=numbers[i];
                foundSecond=true;

            }
        }
        if (foundSecond) {
            System.out.println(large);
            System.out.println(secondLarge);
        }else {
            System.out.println("Not found");
        }


    }
}
