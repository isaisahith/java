package paymentsAdapters;

public class RazorPayAdapter implements Adapter{
    private RazorPay razorPay = new RazorPay();
    public void payment(){
        razorPay.makePayment();
    }
}
