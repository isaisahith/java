package payments;

public class ICICIBank implements Bank{
    public int getBalance(){
        return 100;
    }

    public void TransferAmount(){
        System.out.println("Amount is being transferred..");
    }
}
