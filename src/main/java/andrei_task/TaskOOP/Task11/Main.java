package andrei_task.TaskOOP.Task11;

public class Main {
    public static void main(String[] args) {
        Product laptop = new Product("Ноутбук", 1, 1000);
        Product phone = new Product("Телефон", 1, 600);
        Product pen = new Product("Ручка", 1, 3);

        Order order1 = new Order(6);
        order1.addProduct(laptop);
        order1.addProduct(pen);
        order1.addProduct(phone);

        System.out.println(order1.calculateOrderPrice());
    }
}
