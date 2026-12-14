package andrei_task.TaskOOP.Task1;

public class PushNotification implements Notification{
    private String push;
    private String message;

    public PushNotification(String push, String message) {
        this.push = push;
        this.message = message;
    }

    @Override
    public void send(){
        System.out.println(getType() + " отправлено на "+ getSender() + ": "+ getMessage());
    }

    @Override
    public String getType(){
        return "Push";
    }

    @Override
    public String getSender() {
        return push;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
