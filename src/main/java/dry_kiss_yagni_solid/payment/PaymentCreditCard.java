package dry_kiss_yagni_solid.payment;

public class PaymentCreditCard implements PaymentMethod{
    @Override
    public void pay(double amount) {
        System.out.println("Оплата кредитной картой на сумму " + amount);
    }
}
