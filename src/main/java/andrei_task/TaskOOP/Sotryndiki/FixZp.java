package andrei_task.TaskOOP.Sotryndiki;

public class FixZp extends Employee{

    public FixZp(String name, Double salary) {
        super(name,salary);
    }

    @Override
    public String getName() {
        return super.getName();
    }

    @Override
    public Double getSalary() {
        return super.getSalary();
    }

    @Override
    public void rashet() {
        System.out.println(getName() + " заработал " +getSalary());
    }
}
