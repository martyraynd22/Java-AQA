package DryKissYagniSolid.Payment;

public class PaymentBitcoin implements PaymentMethod{
    @Override
    public void pay(double amount) {
        System.out.println("Оплата Bitcoin на сумму " + amount);
    }
}
