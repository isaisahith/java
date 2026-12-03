package notifications;

public class NotificationService {

    private NotificationSender notificationSender;

    public void notifyUser(){
        notificationSender.send();
    }

    public void setService(NotificationSender notificationSender){
        this.notificationSender = notificationSender;
    }

    public NotificationSender getEmailService(){
        return this.notificationSender;
    }
}
