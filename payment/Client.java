package payment;

import Factory.User;
import Factory.Userfactory;

public class Client {
    public static void main(String[] args){
        Payment p = new UPIPayment();
        p.makePayment(100);
    }
}

