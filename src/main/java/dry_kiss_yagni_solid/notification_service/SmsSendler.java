package dry_kiss_yagni_solid.notification_service;

public class SmsSendler implements MessageSender {
    @Override
    public void sendMessage(String message) {
        System.out.println("Отправка SMS: " + message);
    }
}
