package Varags;

public class VarargsProgram1 {
    public static void main(String[] args){
        System.out.println(average(10, 20, 25));
        System.out.println(average());//NaN (Not a Number)

    }
    static double average(int...  numbers){
        if (numbers.length == 0) {
            return 0.0;
        }
        int sum=0;
        double avg=0;
        for(int i=0;i<numbers.length;i++){
            sum+=numbers[i];

        }
        return (double) sum / numbers.length;
    }
}
