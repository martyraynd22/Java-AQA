package andrei_task.TaskOOP.Sotryndiki;

import java.util.ArrayList;
import java.util.List;

public class SystemEmployee {
    List<Employee> listSotrudnikov;

    public SystemEmployee() {
        this.listSotrudnikov = new ArrayList<>();
    }

    public void addSystem(Employee e){
        if(e == null){
            throw new IllegalArgumentException("Сотрудник не может быть null");
        }
            listSotrudnikov.add(e);
        }

    public void rashetvsex(){
        for (Employee s : listSotrudnikov){
            s.rashet();
        }
    }
}
