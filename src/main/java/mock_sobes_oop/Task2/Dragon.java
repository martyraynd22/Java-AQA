package mock_sobes_oop.Task2;

public class Dragon extends Pet{
    private String name;

    public Dragon(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " ест уголь");
    }

    @Override
    public void sleep() {
        System.out.println(getName() + " спит в пещере");
    }
}
