package Arrays;

public class ArrayPractice2 {
    public static void main(String[] args){

        int[] numbers={10,20,30,40,50};
        numbers[0]=100;
        numbers[2]=300;
        numbers[4]=500;

        for(int i=0;i<numbers.length;i++){
            System.out.println(numbers[i]);
        }
    }
}

