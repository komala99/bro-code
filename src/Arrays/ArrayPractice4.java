package Arrays;

public class ArrayPractice4 {
    public static void main(String[] args){
        String[] foods=new String[3];
        foods[0]="idli";
        foods[1]="vada";
        foods[2]="dosa";
/*
        for(int i=0;i< foods.length;i++){
            System.out.println(foods[i]);

        }

 */
        for(String food:foods){
            System.out.println(food);
        }
    }
}
