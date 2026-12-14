package andrei_task.TaskOOP.Task2;

public abstract class Entity {
    protected String name;
    protected Double salary;

    public Entity(String name,Double salary){
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public Double getSalary() {
        return salary;
    }

    public abstract void paySalary();
}
