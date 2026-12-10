package ArrayPractice;

public class Program3 {
    public static void main(String[] args) {
        int[] numbers = {10, 10, 10, 5} ;
        int min;
        int secondMin;
        if(numbers[0]>numbers[1]){
            min=numbers[1];
            secondMin=numbers[0];
    }else {
            min=numbers[0];
            secondMin=numbers[1];
        }

        for(int i=2;i<numbers.length;i++){
            if(numbers[i]<min){
                secondMin=min;
                min=numbers[i];
            } else if (numbers[i]>min&& numbers[i]<secondMin) {
                secondMin=numbers[i];

            }

        }
        System.out.println(secondMin);
    }
}
