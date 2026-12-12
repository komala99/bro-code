package TwoDimentionalArray;

public class SumProgram {
    public static void main(String[] args){
        /*
        int[][] numbers = {
                {10, 21, 30},
                {41, 50},
                {60, 71, 80, 91}
        };

         */
        int[][] numbers = {
                {10, 21, 30},
                {41, 50},
                {11, 13, 15},
                {60, 71, 80, 91}
        };


        for(int i=0;i<numbers.length;i++){
            int evenCount=0;
            int oddCount=0;
            int evenSum=0;
            int oddSum=0;
            double evenAvg=0;
            double oddAvg=0;
            for(int j=0;j<numbers[i].length;j++){
                if(numbers[i][j]%2==0){

                    evenCount++;
                    evenSum+=numbers[i][j];

                }else {

                    oddSum+=numbers[i][j];
                    oddCount++;

                }
            }
            if(evenCount>0) {
                evenAvg = (double) evenSum / evenCount;
                System.out.println("Even average: " + evenAvg);
            }else {
                System.out.println("No even numbers");
            }
            if(oddCount>0){
                oddAvg=(double)oddSum/oddCount;
                System.out.println("Odd average: " + oddAvg);
            }else {
                System.out.println("No odd numbers");
            }




        }

    }
}
