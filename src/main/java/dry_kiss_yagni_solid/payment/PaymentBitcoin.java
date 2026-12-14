package dry_kiss_yagni_solid.payment;

public class PaymentBitcoin implements PaymentMethod{
    @Override
    public void pay(double amount) {
        System.out.println("Оплата Bitcoin на сумму " + amount);
    }
}
