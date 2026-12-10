package Varags;

public class ArrayMin {
    public static void main(String[] args){
        System.out.println(findMin(12, 45, 7, 89));
        System.out.println(findMin(-10, -5, -20));
        System.out.println(findMin(-50));
        System.out.println(findMin());


    }
    static int findMin(int... numbers){
        if(numbers.length==0){
            throw new IllegalArgumentException("At least one element required");
        }
        int min=numbers[0];
        for(int i=1;i<numbers.length;i++){
            if(numbers[i]<min){
                min=numbers[i];




            }
        }
        return min;
    }
}
