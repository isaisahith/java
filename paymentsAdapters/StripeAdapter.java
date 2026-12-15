package paymentsAdapters;

public class StripeAdapter implements Adapter{
    private Stripe stripe = new Stripe();
    public void payment(){
        stripe.getPayment();
    }
}
