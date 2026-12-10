package ArrayPractice;

public class ThirdLargest {
    public static void main(String[] args) {
        int[] numbers = {10, 25, 8, 40, 30, 40, 15};


        int large = Integer.MIN_VALUE;
        int secondLarge = Integer.MIN_VALUE;
        int thirdLarge = Integer.MIN_VALUE;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > large) {
                thirdLarge = secondLarge;
                secondLarge = large;
                large = numbers[i];
            } else if (numbers[i] < large && numbers[i] > secondLarge) {
                thirdLarge = secondLarge;
                secondLarge = numbers[i];

            } else if (numbers[i] < secondLarge && numbers[i] > thirdLarge) {
                thirdLarge = numbers[i];

            }
        }

    


        System.out.println(thirdLarge);
        }


}
