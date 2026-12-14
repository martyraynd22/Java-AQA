package andrei_task.TaskOOP.Task8;

public class Main {
    public static void main(String[] args) {
        PaymentService p1 = new PaymentService();
        BankCard bankCard = new BankCard("Вася");
        PayPal payPal = new PayPal("Коля");
        Crypto сrypto = new Crypto("Петя");

        p1.addPaymentMethod(сrypto);
        p1.addPaymentMethod(payPal);
        p1.addPaymentMethod(bankCard);
        p1.allPay(1200);
    }
}
