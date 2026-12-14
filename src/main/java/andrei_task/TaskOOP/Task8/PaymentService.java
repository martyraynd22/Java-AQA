package andrei_task.TaskOOP.Task8;

import java.util.ArrayList;
import java.util.List;

public class PaymentService {
    public List<PaymentSystem> paymentSystems;

    public PaymentService(){
        paymentSystems = new ArrayList<>();
    }

    public void allPay(int amont){
        paymentSystems.forEach(s -> s.pay(amont));
    }

    public void addPaymentMethod(PaymentSystem system){
        paymentSystems.add(system);
    }
}
