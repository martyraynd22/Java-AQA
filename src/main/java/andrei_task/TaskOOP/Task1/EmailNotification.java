package andrei_task.TaskOOP.Task1;

public class EmailNotification implements Notification {
    private String email;
    private String message;

    public EmailNotification(String email, String message) {
        this.email = email;
        this.message = message;
    }

    @Override
    public void send(){
        System.out.println(getType() + " отправлен на "+ getSender() + ": "+ getMessage());
    }

    @Override
    public String getType(){
        return "Email";
    }

    @Override
    public String getSender() {
        return email;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
