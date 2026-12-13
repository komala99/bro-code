package Projects;

import java.util.Random;
import java.util.Scanner;

public class RockGame {
    public static void main(String[] args){
        String[] choices = {"Rock", "Paper", "Scissors"};

        Random random=new Random();





        Scanner sc=new Scanner(System.in);

        String userChoice="";
        boolean isValid = false;
        int userScore = 0;
        int computerScore = 0;

        boolean playAgain = true;
        while (playAgain) {
            int computerIndex= random.nextInt(3);
            String computerChoice = choices[computerIndex].toLowerCase();
            isValid = false;
            while (!isValid) {
                System.out.println("Enter your choice (Rock, Paper, Scissors):");
                userChoice = sc.nextLine().toLowerCase();

                if (userChoice.equals("rock") || userChoice.equals("paper") || userChoice.equals("scissors")) {


                    isValid = true;
                } else {
                    System.out.println("Invalid choice");
                    isValid = false;

                }
            }
            System.out.println("User choice :" + userChoice);
            System.out.println("Computer choice :" + computerChoice);





            if (userChoice.equals(computerChoice)) {
                System.out.println("It's a Draw!");
            } else if (userChoice.equals("rock") && computerChoice.equals("scissors")) {
                System.out.println("You won the match");
                userScore++;

            } else if (userChoice.equals("scissors") && computerChoice.equals("rock")) {
                System.out.println("computer wins");
                computerScore++;

            } else if (userChoice.equals("scissors") && computerChoice.equals("paper")) {
                System.out.println("You won the match");
                userScore++;

            } else if (userChoice.equals("paper") && computerChoice.equals("rock")) {

                System.out.println("You won the match");
                userScore++;

            } else {
                System.out.println("Computer wins");
                computerScore++;
            }
            System.out.println("\n--- Current Score ---");
            System.out.println("User Score: " + userScore);
            System.out.println("Computer Score: " + computerScore);



            System.out.println("Do you want to play again? (yes/no)");

            boolean validResponse=false;
            while (!validResponse) {
                String response = sc.nextLine().toLowerCase();



                if (response.equals("yes")) {
                    validResponse = true;
                    playAgain = true;
                } else if (response.equals("no")) {
                    validResponse = true;
                    playAgain = false;
                } else {
                    System.out.println("Please enter yes or no");

                }
            }
        }

        System.out.println("User score :" + userScore);
        System.out.println("Computer score :" + computerScore);

        if(userScore>computerScore){
            System.out.println("User wins overall");

        }else if(computerScore>userScore){
            System.out.println("Computer wins overall");

        }else {
           System.out.println("Overall draw");
        }








        sc.close();
    }
}
