package TwoDimentionalArray;

public class TwoDArray {
    public static void main(String[] args){
        String[] fruits={"banana","coconut","orange"};
        String[] vagetables={"onion","carrot","tomato"};
        String[] meats={"port","chicken","beef"};

        String[][] groceries={fruits,vagetables,meats};
        for(String[] foods:groceries){
            for(String food:foods){
                System.out.print(food+" ");
            }
            System.out.println();
        }

    }
}
