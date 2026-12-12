package TwoDimentionalArray;

public class Program3 {
    public static void main(String[] args){
        /*
        int[][] numbers = {
                {10, 20, 30},
                {40, 50},
                {60, 70, 80, 90}
        };

         */
        int[][] numbers = {
                {10, 21, 30},
                {41, 50},
                {60, 71, 80, 91}
        };

        for(int i=0;i<numbers.length;i++){
            int sum=0;

            for(int j=0;j<numbers[i].length;j++){
                if(numbers[i][j]%2!=0){
                    sum+=numbers[i][j];
                }


            }
            System.out.println("Row "+i+": Sum of its Odd elements is "+sum);
        }
    }
}
