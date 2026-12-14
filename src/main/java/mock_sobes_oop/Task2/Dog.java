package mock_sobes_oop.Task2;

public class Dog extends Pet{
    private String name;

    public Dog(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " ест мясо");
    }

    @Override
    public void sleep() {
        System.out.println(getName() + " спит в будке");
    }
}
