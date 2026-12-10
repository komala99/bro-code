package ArrayPractice;

public class MaxDifferenceProgram {
    public static void main(String[] args){
        int[] numbers = {7, 1, 5, 3, 6, 4};
        int minValue = numbers[0];
        int maxDiff = 0;

        for(int i=0;i<numbers.length;i++){
           if(numbers[i]<minValue) {
               minValue = numbers[i];

           } else if(numbers[i]-minValue>maxDiff){
               maxDiff=numbers[i]-minValue;
           }
        }
        System.out.println(maxDiff);
        System.out.println(minValue);
    }
}
