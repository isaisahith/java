package notifications;

public class EmailService implements NotificationSender{
    public void send(){
        System.out.println("Sending email notification...");
    }
}
