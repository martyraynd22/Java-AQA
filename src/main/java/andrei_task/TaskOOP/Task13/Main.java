package andrei_task.TaskOOP.Task13;

public class Main {
    public static void main(String[] args) {
        Product product1 = new Product("Апельсин",100);
        Product product2 = new Product("Арбуз",500);
        Product product3 = new Product("Яблоко",100);

        ShopCorzine shopCorzine = new ShopCorzine();
        shopCorzine.addProduct(product1,2);
        shopCorzine.addProduct(product2,1);
        shopCorzine.addProduct(product3,1);
        System.out.println(shopCorzine.calculateAllProducts());
        shopCorzine.removeProduct(product1);
        System.out.println(shopCorzine.calculateAllProducts());
        shopCorzine.setProductCount(product2,2);
        System.out.println(shopCorzine.calculateAllProducts());
        shopCorzine.setProductCount(product2,0);
        System.out.println(shopCorzine.calculateAllProducts());


    }
}
