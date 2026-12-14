package dry_kiss_yagni_solid.payment;

public class PaymentPayPal implements PaymentMethod{
    @Override
    public void pay(double amount) {
        System.out.println("Оплата через PayPal на сумму " + amount);
    }
}
