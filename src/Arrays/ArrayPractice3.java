package Arrays;

public class ArrayPractice3 {
    public static void main(String[] args){
        int[] numbers={10,20,30,40,50};

        //Traditional for loop.
        for(int i=0;i<numbers.length;i++){
            System.out.println(numbers[i]);
        }
        System.out.println();

        //Enhanced for loop.
        for(int number:numbers){
            System.out.println(number);
        }
    }
}
