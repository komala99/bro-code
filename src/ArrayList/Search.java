package ArrayList;

import java.util.ArrayList;

public class Search {
    public static void main(String[] args){
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        int target=30;
        int index=0;
        boolean isFound=false;
        for(int i=0;i<numbers.size();i++) {
            if (numbers.get(i) == target) {
                index = i;
                isFound = true;
                break;

            }
        }
            if(isFound){
                System.out.println("Element found at index: "+index);
            }else {
                System.out.println("Element not found ");
            }

        }
    }

