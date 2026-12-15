package abstractFactory;

import notifications.*;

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


