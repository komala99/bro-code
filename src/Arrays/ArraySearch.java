package Arrays;

public class ArraySearch {
    public static void main(String[] args){
        int[] numbers={1,9,2,8,3,5,4};
        int target=10;
        boolean found = false;

        for(int i=0;i<numbers.length;i++){
            //Linear Search algorithm
            if(numbers[i]==target){
                found=true;
                break;
            }
        }
        if(found){
            System.out.println("Element found");
        }else {
            System.out.println("Element not found!");
        }
    }
}
