package Arrays;

import java.util.Arrays;

public class Array {
    public static void main(String[] args){
       // Array->An array is a fixed-size collection of elements of the same data type.
       //Remember that Java arrays use zero-based indexing.
        //For an array of length 3, valid indexes are 0, 1 and 2.
        //Accessing fruits[3] causes an ArrayIndexOutOfBoundsException.
        String[] fruits={"apple","orange","banana"};
        //String[] ->declares an array of Strings.
        //fruits->reference variable[array name]
        //apple,orange,banana->array elements

        //how we access array elements.
        //we access array elements through index.

       // System.out.println(fruits);
        //if we try to access array elements by array name ,we know already array is reference datatype,provides memory address.

        //System.out.println(fruits[0]);
        //gives array element at index 0.

        //by specifying array index we change the array element.
        fruits[0]="coconut";
        System.out.println(fruits[0]);

        //if we need length of array there is build in length property.
        //length is a property of arrays.
        // It is not a method.
        // Don't write fruits.length().
        int numberOfElements= fruits.length;
        System.out.println(numberOfElements);

        //print all array elements using for loop.
        // int i = 0 — starts at index 0.
        // i < fruits.length — checks whether the index is valid.
        //fruits[i] — accesses the current element.
        // i++ — increments the index.
        for(int i=0;i< fruits.length;i++){
            System.out.println(fruits[i]);
        }

        System.out.println();

        Arrays.sort(fruits);
        //This sorts the array in ascending alphabetical order for Strings.
        //Arrays.sort() modifies the original array. It doesn't create a separate sorted array.

        //print using enhanced for loop [if you doesn't need index].
        //This is also called a for-each loop.
        //
        //Use it when you want to access every element without needing its index.
        for(String fruit:fruits){
            System.out.println(fruit);
        }

        Arrays.fill(fruits,"pineapple");
        for(String fruit:fruits){
            System.out.println(fruit);
        }

    }


}
