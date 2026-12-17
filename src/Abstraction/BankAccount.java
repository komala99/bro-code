    package Abstraction;

    public abstract class BankAccount {

            String accountHolder;
            double balance;

        BankAccount(String accountHolder,double balance){
            this.accountHolder=accountHolder;
            this.balance=balance;

        }
        void displayBalance(){
            System.out.println(accountHolder);
            System.out.println(balance);
        }
        abstract  void calculateInterest();


    }
    class SavingsAccount extends BankAccount{
        SavingsAccount(String accountHolder,double balance){
           super(accountHolder,balance);
        }
        @Override//indicates that you're implementing an inherited method.
        void calculateInterest() {
            System.out.println("Calculating savings account interest");
        }
    }
