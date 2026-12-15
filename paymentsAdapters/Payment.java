package paymentsAdapters;

public class Payment {
    Adapter adapter = new StripeAdapter();
    public void payment(){
        adapter.payment();
    }
}
