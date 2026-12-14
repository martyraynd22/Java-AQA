package andrei_task.TaskOOP.Task2;

public class HoursSalary extends Entity{
    private int hours;

    public HoursSalary(String name,double salary,int hours){
        super(name,salary);
        this.hours = hours;
    }

    @Override
    public void paySalary(){
        System.out.println(getName() + " получил " + getSalary() * getHours());
    }

    public int getHours() {
        return hours;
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
