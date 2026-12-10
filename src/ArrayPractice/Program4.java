package ArrayPractice;

public class Program4 {
    public static void main(String[] args){
       // int[] numbers = {12, 45, 7, 89, 23, 56};
       // int[] numbers = {10, 10, 10, 5};
       // int[] numbers = {-10, -5, -20, -3, -15};
       // int[] numbers = {20, 20, 15, 15, 10, 10, 5};
       // int[] numbers = {-5, -5, -10, -10, -15};
        int[] numbers = {7, 7, 7, 7};
        int large=Integer.MIN_VALUE;
        int secondLarge=Integer.MIN_VALUE;
        boolean found=false;


        for(int i=0;i<numbers.length;i++){

            if(numbers[i]>large){
                secondLarge=large;
                large=numbers[i];
            }else if(numbers[i]<large&& numbers[i]>secondLarge){
                secondLarge=numbers[i];
                found=true;

            }
        }
        //System.out.println(large);
        //System.out.println(secondLarge);
        if (found){
            System.out.println(secondLarge);
        }else {
            System.out.println("Not found");
        }

    }
}
