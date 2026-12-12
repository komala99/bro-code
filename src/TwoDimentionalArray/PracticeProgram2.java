package TwoDimentionalArray;

public class PracticeProgram2 {
    public static void main(String[] args){
        int[][] numbers = {
                {10, 20, 30},
                {40, 50},
                {60, 70, 80, 90}
        };


        for(int i=0;i<numbers.length;i++){
            int evenCount=0;
            int oddCount=0;
            for(int j=0;j<numbers[i].length;j++){
                if(numbers[i][j]%2==0){
                    evenCount++;
                }else  {
                    oddCount++;
                }

            }
            System.out.println("Row "+i+" : Even ="+evenCount+","+"odd ="+oddCount );
        }

    }
}
