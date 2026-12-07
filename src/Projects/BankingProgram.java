package Projects;


import java.util.Scanner;

public class BankingProgram {
   static int totalDeposit=0;
    static int totalWithdraw=0;
    static Scanner sc=new Scanner(System.in);

    public static void main(String[] args) {
        //JAVA BANKING PROGRAM
        System.out.println("__________________________________");
        System.out.println("JAVA BANKING PROGRAM");
        System.out.println("__________________________________");
        System.out.println("1.Show balance");
        System.out.println("2.Deposit");
        System.out.println("3.Withdraw");
        System.out.println("4.Exit");
        System.out.println("__________________________________");


        double balance = 0;
        boolean isRunning = true;
        int choice;




        while (isRunning) {
            System.out.println("Enter your choice:");
            choice = sc.nextInt();


            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> {
                    balance += deposit();



                }
                case 3 -> {
                    balance -=  withdraw(balance);



                }
                case 4 -> {
                    isRunning = false;
                    summary();
                System.out.println("Thank You! Have a nice day");
                }
                default -> System.out.println("Invalid choice");
            }


        }
        sc.close();
    }
    static void showBalance(double balance){
        if(balance<=0){
            System.out.println("No funds");
        }else{
            System.out.printf("Your Balance: ₹%.2f\n",balance);
        }


        //for rupees symbol ctrl+alt+4

    }
    static double deposit() {
        System.out.println("Enter amount you need to deposit");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return 0;
        }else {
            System.out.println("Deposit successfully done");
            totalDeposit++;
            System.out.println("Total Successful Deposits :"+totalDeposit);




        }
        return amount;
    }
    static double withdraw(double  balance){

        System.out.println("Enter amount you need to withdraw");
        double amount = sc.nextDouble();

        if(amount>balance){
            System.out.println("Insufficient funds");
            return 0;
        }else if(amount<=0){
            System.out.println("Amount must be greater than zero.");
            return 0;
        }else{
            System.out.println("Withdraw successful");
            totalWithdraw++;
            System.out.println("Total Successful Withdrawals :"+totalWithdraw);


            return amount;

        }



    }

    static void summary(){
        System.out.println("----------------");
        System.out.println("Total Successful Deposits :"+totalDeposit);
        System.out.println("Total Successful Withdrawals :"+totalWithdraw);
        System.out.println("Total Successful Transactions :"+(totalWithdraw+totalDeposit));
        System.out.println("----------------");
    }






}
