package andrei_task.TaskOOP.Task2;

public class FixSalary extends Entity{

    public FixSalary(String name,double salary){
        super(name,salary);
    }

    @Override
    public void paySalary(){
        System.out.println(getName() + " получил " + getSalary());
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Double getSalary() {
        return super.getSalary();
    }
}
