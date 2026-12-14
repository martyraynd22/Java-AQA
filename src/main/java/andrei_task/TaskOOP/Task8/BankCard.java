package andrei_task.TaskOOP.Task8;

public class BankCard implements PaymentSystem {
    private final String owner;

    public BankCard(String owner) {
        this.owner = owner;
    }

    @Override public String getOwner() { return owner; }
    @Override public String getType() { return "Карта"; }

    @Override
    public void pay(int amount) {
        // своя логика: списание с карты
        System.out.println("Карта " + owner + " оплатила " + amount);
    }
}

