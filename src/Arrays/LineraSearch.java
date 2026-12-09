package Arrays;

public class LineraSearch {
    public static void main(String[] args){
        int[] numbers = {5, 2, 8, 2, 9, 2, 4};
        int target = 2;
        int total=0;

        for(int i=0;i<numbers.length;i++){
            if(numbers[i]==target){
                System.out.println("Target found at index:"+i);
                total++;
            }
        }

        System.out.println("Total occurrences:"+total);
    }
}
