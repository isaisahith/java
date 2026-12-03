package payments;

import java.util.*;

public class Client {
    public static void main(String[] args){
        Bank iciciBank =  new ICICIBank();
        Bank yesBank = new YesBank();


        PhonePe phonePe = new PhonePe();
        phonePe.setBank(iciciBank);

        phonePe.transferAmount();


        List<Integer> list = new ArrayList<>();

        List<Integer> list2 = new LinkedList<>();

        Map<Integer, Integer> map= new TreeMap<>();
    }
}

// Solid principles
// Advance java
