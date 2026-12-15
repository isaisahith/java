package bank;

public class Loan {
    private int id;
    private int amount;
    private static int count = 1000;

    public Loan(int amount){
        this.amount = amount;
        this.id = count;
        count++;
    }

    public int getId(){
        return this.id;
    }
}
