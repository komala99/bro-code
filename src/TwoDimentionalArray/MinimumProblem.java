package TwoDimentionalArray;

public class MinimumProblem {
    public static void main(String[] args){
        int[][] numbers = {
                {10, 20, 30},
                {40, 50},
                {60, 70, 80, 90}
        };
        int min=Integer.MAX_VALUE;
        int minRow=0;

        for(int i=0;i< numbers.length;i++){
            int sum=0;

            for(int j=0;j<numbers[i].length;j++){
                sum+=numbers[i][j];

            }
            if(sum<min){
                min=sum;
                minRow=i;
            }

            System.out.println("Row "+i+"Sum :"+sum);
        }
        System.out.println("Minimum sum:"+min);
        System.out.println("Row with minimum sum:"+minRow);
    }
}
