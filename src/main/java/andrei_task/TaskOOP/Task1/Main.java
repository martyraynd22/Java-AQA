package andrei_task.TaskOOP.Task1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    List<Notification> notifications = new ArrayList<>();

    public void addNotification(Notification notification){
        if (notification == null){
            throw new NullPointerException("Не может быть null");
        }
        notifications.add(notification);
    }

    public void sendAllV2(){
        notifications.forEach(Notification::send);
    }


    public void sendAll(){
        for (Notification s : notifications){
            s.send();
        }
    }

    public static void main(String[] args) {
        EmailNotification e1 = new EmailNotification("danila@mail.ru","Ваш заказ готов");
        PhoneNotification e2 = new PhoneNotification("+1234567","Код подтверждения 1234");
        PushNotification e3 = new PushNotification("Danila","У вас новое сообщение");

        Main main = new Main();
        main.addNotification(e1);
        main.addNotification(e2);
        main.addNotification(e3);

        main.sendAll();
        main.sendAllV2();


    }
}
