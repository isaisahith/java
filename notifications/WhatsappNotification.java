package notifications;

public class WhatsappNotification implements NotificationSender{
    @Override
    public void send() {
        System.out.println("Sending WhatsApp notification...");
    }
}
