package payment;

public class NetBankingPayment implements Payment{
    @Override
    public void makePayment(int amount) {
        System.out.println("Making NetBanking payment of "+amount);
    }

    @Override
    public void displayPaymentStatus() {
        System.out.println("NetBanking payment status");
    }
}
