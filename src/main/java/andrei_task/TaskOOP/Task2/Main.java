package andrei_task.TaskOOP.Task2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    List<Entity> rabotiagi = new ArrayList<>();
    public void addEntity(Entity entity){
        rabotiagi.add(entity);
    }

    public void showAllSalary(){
        rabotiagi.forEach(Entity::paySalary);
    }
    public static void main(String[] args) {
        FixSalary s1 = new FixSalary("Andrei",1900.0);
        HoursSalary s2 = new HoursSalary("Danila",190.0,7);
        PercentSalary s3 = new PercentSalary("Sofa",1900.0,30);

        Main m = new Main();
        m.addEntity(s1);
        m.addEntity(s2);
        m.addEntity(s3);
        m.showAllSalary();


    }
}
