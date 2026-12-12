package TwoDimentionalArray;

public class PracticeProgram {
    public static void main(String[] args){
        int[][] numbers = {
                {10, 20, 30},
                {40, 50},
                {60, 70, 80, 90}
        };

        for (int i = 0; i < numbers.length; i++) {
            int small=Integer.MAX_VALUE;
            for (int j = 0; j < numbers[i].length; j++) {
                if(numbers[i][j]<small){
                    small=numbers[i][j];
                }


                //to access every element in array.
            }
            System.out.println("Row " + i + " minimum: " + small);

        }

    }
}
