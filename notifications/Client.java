package notifications;

import payments.Bank;
import payments.ICICIBank;
import payments.PhonePe;
import payments.YesBank;

import java.util.*;

public class Client {
    public static void main(String[] args){
        NotificationSender es = new EmailService();
        NotificationSender sm = new SMSService();
        NotificationSender wp = new WhatsappNotification();

        NotificationService ns = new NotificationService();

        ns.setService(es);
        ns.notifyUser();





    }
}


