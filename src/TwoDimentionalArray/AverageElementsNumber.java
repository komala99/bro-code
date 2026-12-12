package TwoDimentionalArray;

public class AverageElementsNumber {
    public static void main(String[] args){
        int[][] numbers = {
                {10, 20, 30},
                {40, 50},
                {60, 70, 80, 90}
        };
        double average=0;
        int total=0;





        for(int i=0;i<numbers.length;i++){
            int numberOfElements=numbers[i].length;
            total+=numbers[i].length;
            System.out.println("Row " + i + " elements: " + numberOfElements);

        }
       average = (double)total/ numbers.length;

        System.out.println("Total elements:"+total);
        System.out.println("Average elements per row:"+average);


    }
}
