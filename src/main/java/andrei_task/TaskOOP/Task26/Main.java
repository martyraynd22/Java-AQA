package andrei_task.TaskOOP.Task26;

public class Main {
    public static void main(String[] args) {
        Inventory i = new Inventory();
        Item potion1 = new Item("Бутылка лечения");
        Item arroy = new Item("Стрелы");

        i.addToInventory(arroy,6);
        System.out.println(i.checkItem("Стрелы"));
        i.useItem(arroy);
        System.out.println(i.checkCountItem("Стрелы"));
        i.addToInventory(potion1,2);
        i.showAllItems();
        i.useItem(potion1);
        i.useItem(potion1);
        i.useItem(potion1);
        i.useItem(potion1);
        i.useItem(potion1);
    }
}
