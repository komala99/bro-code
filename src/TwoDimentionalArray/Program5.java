package TwoDimentionalArray;

public class Program5 {
    public static void main(String[] args){
        int[][] numbers = {
                {45, 20},
                {10, 80, 30},
                {5, 60}
        };
        int large=numbers[0][0];
        for(int i=0;i<numbers.length;i++){
            for(int j=0;j<numbers[i].length;j++){
                if(numbers[i][j]>large){
                    large=numbers[i][j];
                }
            }
        }
        System.out.println(large);
    }
}
