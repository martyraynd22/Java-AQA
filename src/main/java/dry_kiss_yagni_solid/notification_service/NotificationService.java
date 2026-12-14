package dry_kiss_yagni_solid.notification_service;

public class NotificationService {
    private final MessageSender sender;

    public NotificationService(MessageSender sender) {
        this.sender = sender;
    }

    public void sendNotification(String message){
    sender.sendMessage(message);
    }
}

