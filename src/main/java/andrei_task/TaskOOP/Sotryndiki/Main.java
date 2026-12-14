package andrei_task.TaskOOP.Sotryndiki;

public class Main {
    public static void main(String[] args) {
        SystemEmployee system = new SystemEmployee();
        FixZp danila = new FixZp("Данила", 150000.0);
        FixZp katya = new FixZp("Катя", 120000.0);
        FixZp vasya = new FixZp("Вася", 140000.0);

        system.addSystem(danila);
        system.addSystem(katya);
        system.addSystem(vasya);
        system.rashetvsex();
    }
}
