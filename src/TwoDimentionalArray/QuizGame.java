package TwoDimentionalArray;

import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] questions = {
                {"Which language runs on the JVM?", "Python", "Java", "C", "HTML", "B"},
                {"Which keyword creates an object?", "class", "static", "new", "void", "C"},
                {"Which data type stores true or false?", "int", "String", "char", "boolean", "D"}
        };
        int score = 0;



        for (int i = 0; i < questions.length; i++) {
            boolean isValid = false;
            System.out.println("Question " + (i + 1) + " of " + questions.length);

            System.out.println(questions[i][0]);
            for (int j = 1; j < questions[i].length - 1; j++) {
                System.out.println("ABCD".charAt(j - 1) + ". " + questions[i][j]);

            }
            String option = "";
            while (!isValid) {

                System.out.println("Enter option[A/B/C/D] :");
                option = sc.nextLine().trim().toUpperCase();

                if (option.equals("A") || option.equals("B") ||
                        option.equals("C") || option.equals("D")) {
                    isValid = true;
                } else {
                    System.out.println("Invalid option. Try again!");
                    isValid = false;
                }
            }


            if (option.equals(questions[i][5])) {
                System.out.println("Correct answer!");
                score++;

            } else {
                System.out.println("Wrong answer!");
                System.out.println("Correct answer: " + questions[i][5]);
            }
        }
        System.out.println("Final Score: " + score + "/" + questions.length);
        if(score== questions.length){
            System.out.println("Excellent!");
        } else if (score==2) {
            System.out.println("Good job!");
        } else if (score==1) {
            System.out.println("Keep practising!");
        }else {
            System.out.println("Better luck next time!");
        }
        double percentage = (double) score / questions.length * 100;
        System.out.println("Percentage: " + percentage + "%");
        if (percentage >= 90) {
            System.out.println("Excellent!");
        } else if (percentage >= 80) {
            System.out.println("Very good!");
        } else if (percentage >= 60) {
            System.out.println("Good job!");
        } else {
            System.out.println("Keep practising!");
        }








    }
}
