package notifications;

public class SMSService implements NotificationSender {

    @Override
    public void send() {
        System.out.println("Sending SMS notification...");
    }
}
