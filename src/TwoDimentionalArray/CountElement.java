package TwoDimentionalArray;

public class CountElement {
    public static void main(String[] args){
        int[][] numbers = {
                {45, 20},
                {10, 80, 30},
                {5, 60}
        };
        int count=0;
        int target = 60;
                for(int i=0;i<numbers.length;i++) {
                    for (int j = 0; j < numbers[i].length; j++) {
                        if (numbers[i][j] == target) {
                            count++;
                            System.out.println("Found at row "+i+",column "+j);
                        }

                    }
                }
       System.out.println(target + " appears: " + count);

    }
}
