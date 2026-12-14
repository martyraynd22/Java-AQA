package andrei_task.TaskOOP.Task11;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    public List<Product> productsOrder;

    public Order(int orderId){
        this.orderId = orderId;
        this.productsOrder = new ArrayList<>();
    }

    public int getOrderId() {
        return orderId;
    }

    public void addProduct(Product product){
        productsOrder.add(product);
    }

    public int calculateOrderPrice(){
       return productsOrder.stream()
               .mapToInt(s-> s.getPrice() * s.getCount())
               .sum();
    }
}
