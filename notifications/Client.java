package notifications;

import payments.Bank;
import payments.ICICIBank;
import payments.PhonePe;
import payments.YesBank;

import java.util.*;

public class Client {
    public static void main(String[] args){
        EmailService emailService = new EmailService();
        SMSService sm = new SMSService();
        WhatsappNotification wp = new WhatsappNotification();

        List<NotificationSender> notificationSenders = List.of(emailService, sm, wp);

        NotificationService ns = new NotificationService();

        for(NotificationSender n: notificationSenders){
            ns.setService(n);
            ns.notifyUser();
        }

    }
}


