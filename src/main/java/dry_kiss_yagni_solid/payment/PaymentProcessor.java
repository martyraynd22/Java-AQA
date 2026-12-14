package dry_kiss_yagni_solid.payment;

public class PaymentProcessor {
    public void processPayment(PaymentMethod method, double amount) {
        method.pay(amount);
    }

    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.processPayment(new PaymentBitcoin(),10);
        paymentProcessor.processPayment(new PaymentPayPal(),35);
        paymentProcessor.processPayment(new PaymentCreditCard(),500);
    }
}
