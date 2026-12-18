package Polymorphism;

interface Payment {
    void pay(double amount);
}
class UpiPayment implements Payment{
    @Override
    public void pay(double amount){
        System.out.printf("Paid ₹%f using UPI%n",amount);
    }
}
class CreditCardPayment implements Payment{
    @Override
    public void pay(double amount){
        System.out.printf("Paid ₹%.1f using Credit Card%n", amount);
    }
}

