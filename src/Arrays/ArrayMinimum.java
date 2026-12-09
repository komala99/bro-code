package Arrays;

public class ArrayMinimum {
    public static void main(String[] args){
        int[] numbers = {45, 12, 89, 23, 5, 100, 67};
        int min=numbers[0];
        for(int i=1;i<numbers.length;i++){
            if(numbers[i]<min){
               min=numbers[i];
            }
        }
        System.out.println("Minimum element:"+min);
    }
}
