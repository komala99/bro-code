package Varags;

public class CountOccurence {
    public static void main(String[] args){
        System.out.println(countOccurrences(5, 10, 5, 20, 5, 30, 5));
        System.out.println(countOccurrences(23));
    }



    static int countOccurrences(int target, int... numbers){
        if(numbers.length==0){
            throw new IllegalArgumentException("At least one element required to compare");
        }
        int count=0;
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]==target){
                count++;
            }
        }
        return count;
    }
}
