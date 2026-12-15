package dry_kiss_yagni_solid.notification_service;

public class Main {
    public static void main(String[] args) {
        NotificationService emailService = new NotificationService(new EmailSendler());
        NotificationService smsService = new NotificationService(new SmsSendler());
        emailService.sendNotification("Привет по email");
        smsService.sendNotification("Привет по SMS");
    }
}
