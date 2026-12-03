package payments;

public class PhonePe {

    private Bank bank;


    //checkBalance
    public void checkBalance(){
        System.out.println("The available balance is "+bank.getBalance());
    }

    //TransferAmount
    public void transferAmount(){
        bank.TransferAmount();
    }

    public void setBank(Bank bank){
        this.bank = bank;
    }

    public Bank getBank(){
        return  this.bank;
    }
}

// Interfaces -> contract of behaviours to be implemented
