package Varags;

public class VarargsExample {
    public static void main(String[] args){
        System.out.println(findMax(12, 45, 7, 89, 23, 56));
        System.out.println(findMax());
    }
    static int findMax(int... numbers){
        if (numbers.length == 0) {
            throw new IllegalArgumentException("At least one number is required");
        }
        int max=numbers[0];
        for(int i=1;i<numbers.length;i++){
            if(numbers[i]>max){
                max=numbers[i];
            }
        }
        return max;
    }
}
