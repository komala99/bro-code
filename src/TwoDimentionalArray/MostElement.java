package TwoDimentionalArray;

public class MostElement {
    public static void main(String[] args){
        int[][] numbers = {
                {10, 20, 30},
                {40, 50},
                {60, 70, 80, 90}
        };
        int mostElements=numbers[0].length;
        int count=0;
        int row=0;
        for(int i=0;i< numbers.length;i++){
            if(numbers[i].length>mostElements){
                mostElements=numbers[i].length;
                    row=i;

                }


        }
        System.out.println("Row with most elements:"+mostElements);
        System.out.println("Index :"+row);



    }
}
