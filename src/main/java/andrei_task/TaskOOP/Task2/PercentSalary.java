package andrei_task.TaskOOP.Task2;

public class PercentSalary extends Entity{
    private double percent;


    public PercentSalary(String name,double salary,double percent){
        super(name,salary);
        this.percent = percent;
    }

    @Override
    public void paySalary(){
        System.out.println(getName() + " получил " + (getSalary() * getPercent())/ 100);
    }

    @Override
    public String getName() {
        return name;
    }

    public double getPercent() {
        return percent;
    }

    @Override
    public Double getSalary() {
        return super.getSalary();
    }
}
