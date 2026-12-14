package andrei_task.TaskOOP.Task8;

public interface PaymentSystem {
    String getOwner();
    String getType();

    void pay(int amount);
}
