package andrei_task.TaskOOP.Task1;

public class PhoneNotification implements Notification{
    private String phone;
    private String message;

    public PhoneNotification(String phone, String message) {
        this.phone = phone;
        this.message = message;
    }

    @Override
    public void send(){
        System.out.println(getType() + " отправлено на "+ getSender() + ": "+ getMessage());
    }

    @Override
    public String getType(){
        return "SMS";
    }

    @Override
    public String getSender() {
        return phone;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
