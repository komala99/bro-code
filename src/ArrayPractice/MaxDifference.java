package ArrayPractice;

public class MaxDifference {
    public static void main(String[] args){
        //int[] numbers = {7, 1, 5, 3, 6, 4};
        //int[] numbers = {9, 7, 5, 3, 1};
        int[] numbers = {2, 8, 1, 10, 4};
        int maxDiff=0;

        for(int i=0;i<numbers.length;i++){
            for(int j=i+1;j<numbers.length;j++){
                if(numbers[j]-numbers[i]>maxDiff){
                    maxDiff=numbers[j]-numbers[i];


                }

            }
        }
        System.out.println(maxDiff);
    }
}
