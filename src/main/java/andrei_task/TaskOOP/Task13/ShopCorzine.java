package andrei_task.TaskOOP.Task13;

import java.util.ArrayList;
import java.util.List;

public class ShopCorzine {
    private List<Product> products;

    public ShopCorzine(){
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product, int count){
        product.setCount(count);
        products.add(product);
    }

    public void removeProduct(Product product){
        for (Product product1 : products){
            if (product1.getName() == product.getName()){
                if(product1.getCount() >= 1) {
                    product1.setCount(product1.getCount() - 1);
                }
            }
            if (product1.getCount() == 0 ){
                products.remove(product);
            }
        }
    }

    public void setProductCount(Product product,int count){
        for (Product product1 : products){
            if (product1.getName() == product.getName()){
                product1.setCount(count);
            }
        }
    }

    public void showShopCorzine(){
        for (Product p : products){
            System.out.println(p.getName() + " - " + p.getPrice() + " x " + p.getCount());
        }
    }

    public double calculateAllProducts(){
        return products.stream()
                .mapToDouble(s-> s.getPrice() * s.getCount())
                .sum();
    }

}
