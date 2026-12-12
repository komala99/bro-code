package TwoDimentionalArray;

public class LessElements {
    public static void main(String[] args){
        int[][] numbers = {
                {10, 20, 30},
                {40, 50},
                {60, 70, 80, 90}
        };
        int minElements=numbers.length;
        int index=0;
        for(int i=0;i<numbers.length;i++){
            if(numbers[i].length<minElements){
                minElements=numbers[i].length;
                index=i;
            }
        }
        System.out.println("Number of minElements :"+minElements);
        System.out.println("minimum elements row : "+index);
    }
}
