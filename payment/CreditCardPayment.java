package payment;

public class CreditCardPayment implements Payment{
    @Override
    public void makePayment(int amount) {
        System.out.println("Making CreditCard payment of "+amount);
    }

    @Override
    public void displayPaymentStatus() {
        System.out.println("CreditCard payment status");
    }
}
