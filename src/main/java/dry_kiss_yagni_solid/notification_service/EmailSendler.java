package dry_kiss_yagni_solid.notification_service;

public class EmailSendler implements MessageSender {
    @Override
    public void sendMessage(String message) {
        System.out.println("Отправка email: " + message);
    }
}

