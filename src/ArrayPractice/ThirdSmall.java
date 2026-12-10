package ArrayPractice;

public class ThirdSmall {
    public static void main(String[] args){
        int[] numbers = {8, 10, 15, 20};
        int small=Integer.MAX_VALUE;
        int secondSmall=Integer.MAX_VALUE;
        int thirdSmall=Integer.MAX_VALUE;
        boolean foundThird = false;


        for(int i=0;i<numbers.length;i++){
            if(numbers[i] <small){
                thirdSmall=secondSmall;
                secondSmall=small;
                small=numbers[i];

            }else if(numbers[i]>small&& numbers[i]<secondSmall){
                thirdSmall=secondSmall;
                secondSmall=numbers[i];
            }else if(numbers[i]>secondSmall&& numbers[i]<thirdSmall){
                thirdSmall=numbers[i];
                foundThird=true;
            }
        }
        if(foundThird){
            System.out.println(thirdSmall);
        }else{
            System.out.println("Not found");
        }

    }

}
