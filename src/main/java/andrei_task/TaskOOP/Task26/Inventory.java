package andrei_task.TaskOOP.Task26;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    public Map<String,Integer> inventory;

    public Inventory() {
        this.inventory = new HashMap<>();
    }

    public void addToInventory(Item item, int delta){
        inventory.merge(item.getName(),delta, Integer :: sum );
    }

    public void useItem(Item item){
        try {
            if (!inventory.containsKey(item.getName())) {
                System.out.println("Айтема нет");
            }
            if (checkCountItem(item.getName().toString()) == 0) {
                inventory.remove(item.getName());
            } else {
                inventory.computeIfPresent(item.getName(), (k, v) -> v - 1);
            }
        }
        catch (NullPointerException e){
            System.out.println("Айтем был удален из инвентаря");
        }
    }

    public boolean checkItem(String name){
        if (inventory.containsKey(name)){
            return true;
        }
        else {
            return false;
        }
    }

    public int checkCountItem(String name){
        return inventory.get(name).intValue();
    }

    public void showAllItems() {
        inventory.entrySet().stream()
                .forEach(s -> System.out.println(s.getKey() + " -> " + s.getValue()));
    }

}
