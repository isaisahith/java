package payment;

public class UPIPayment implements Payment{
    @Override
    public void makePayment(int amount) {
        System.out.println("Making UPI payment of "+amount);
    }

    @Override
    public void displayPaymentStatus() {
        System.out.println("UPI payment status");
    }
}
