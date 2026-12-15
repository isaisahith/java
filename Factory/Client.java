package Factory;

import notifications.*;

public class Client {
    public static void main(String[] args){
            String u = "admin";
            User user = generateUser(u);


    }

    public static User generateUser(String u){
      return Userfactory.getUser(u);
    }
}
//  SRP
// Abstract factory
// Strategy
// Adapter

