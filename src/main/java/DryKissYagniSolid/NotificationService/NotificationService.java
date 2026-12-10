package DryKissYagniSolid.NotificationService;

public class NotificationService {
    private final MessageSender sender;

    public NotificationService(MessageSender sender) {
        this.sender = sender;
    }

    public void sendNotification(String message){
    sender.sendMessage(message);
    }

    public static void main(String[] args) {
        MessageSender email = new EmailSender();
        NotificationService notificationService = new NotificationService(email);
        notificationService.sendNotification("Примет мир!");
    }
}

