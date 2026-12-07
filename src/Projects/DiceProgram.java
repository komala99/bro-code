package Projects;

import java.util.Random;
import java.util.Scanner;

public class DiceProgram {
    public static void main(String[] args) {
        //Java Dice Rolling Program

        System.out.println("=============================");
        System.out.println("\tJAVA DICE ROLLER\t");
        System.out.println("=============================");
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String play = "";

        while (!play.equals("q")) {
            System.out.println("Enter r to roll or q to quit");
             play = sc.nextLine().toLowerCase().trim();

             if (play.equals("r")) {
                int randomNumber = random.nextInt(1, 7);
                System.out.println("You rolled: " + randomNumber);
            }
            else if (play.equals("q")) {
                System.out.println("Thank you for playing!");
            }
            else {
                System.out.println("Invalid input!");
            }

        }
        sc.close();
    }
}