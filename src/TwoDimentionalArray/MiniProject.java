package TwoDimentionalArray;



public class MiniProject {
    public static void main(String[] args){
        /*
        int[][] numbers = {
                {12, 15, 20},
                {30, 45},
                {10, 25, 40, 55}
        };

         */
        int[][] numbers = {
                {-10, -20, -30},
                {-5, -15},
                {-40, -50, -60}
        };
        int max = Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        int maxRow=0;
        int minRow=0;
        for (int i=0;i< numbers.length;i++){

            int sum=0;
            int evenCount=0;
            int oddCount=0;

            for(int j=0;j<numbers[i].length;j++){
                sum+=numbers[i][j];
                if(numbers[i][j]%2==0){
                    evenCount++;
                }else {
                    oddCount++;
                }

            }
            if(sum>max){
                max=sum;
                maxRow=i;
            }
            if(sum<min){
                min=sum;
                minRow=i;

            }
            System.out.println("Row "+i+":");
            System.out.println("Sum :"+sum);
            System.out.println("Even count :"+evenCount);
            System.out.println("Odd count :"+ oddCount);
        }
        System.out.println("Maximum row sum:"+max);
        System.out.println("Row with maximum sum:"+maxRow);
        System.out.println("Minimum row sum: " + min);
        System.out.println("Row with minimum sum: " + minRow);
    }
}
