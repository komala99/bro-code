package Polymorphism;

public class Main {
    public static void main(String[] args){
        /*
        UpiPayment u=new UpiPayment();
        u.pay(500);
        CreditCardPayment c=new CreditCardPayment();
        c.pay(500);

         */
        Payment p=new UpiPayment();
        p.pay(500);
        p=new CreditCardPayment();
        p.pay(500);

    }
}
