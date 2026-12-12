package TwoDimentionalArray;

public class TwoDArray5 {
    public static void main(String[] args){
        int[][] numbers = {
                {10, 20, 30},
                {40, 50},
                {60, 70, 80, 90}
        };
        int max = Integer.MIN_VALUE;
        int maxRow=0;

        for(int i=0;i<numbers.length;i++){
            int sum=0;
            for(int j=0;j<numbers[i].length;j++){
               sum +=numbers[i][j];

            }
            if(sum>max){
                max=sum;
                maxRow=i;
            }
            System.out.println("Row :" +i+" sum = "+sum);


        }
        System.out.println("Maximum sum:"+max);
        System.out.println("Row with maximum sum:"+maxRow);

    }
}
