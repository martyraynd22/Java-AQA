package andrei_task.TaskAlg;

import java.util.*;

public class TaskMock1 {
    Map<Integer, List<Integer>> monetki;

    public TaskMock1(){
        this.monetki = new HashMap<>();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TaskMock1 taskMock1 = (TaskMock1) o;
        return Objects.equals(monetki, taskMock1.monetki);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(monetki);
    }

    public static int stopka(Map<Integer, List<Integer>> monetki){
        int count = 0;
        for (Map.Entry<Integer, List<Integer>> s : monetki.entrySet()){
            for (int i = 0; i < s.getKey(); i ++){
                if(s.getKey() == 10){
                    break;
                }
               count += s.getValue().get(i);
            }
        }
        return 10 - count % 10;
    }

    public static void main(String[] args) {
        TaskMock1 taskMock1 = new TaskMock1();

        taskMock1.monetki.put(1,new ArrayList<>(List.of(10,10,10,10,10,10,10,10,10,10)));
        taskMock1.monetki.put(2,new ArrayList<>(List.of(10,10,10,10,10,10,10,10,10,10)));
        taskMock1.monetki.put(4,new ArrayList<>(List.of(10,10,10,10,10,10,10,10,10,10)));
        taskMock1.monetki.put(5,new ArrayList<>(List.of(10,10,10,10,10,10,10,10,10,10)));
        taskMock1.monetki.put(3,new ArrayList<>(List.of(9,9,9,9,9,9,9,9,9,9)));
        taskMock1.monetki.put(6,new ArrayList<>(List.of(10,10,10,10,10,10,10,10,10,10)));
        taskMock1.monetki.put(7,new ArrayList<>(List.of(10,10,10,10,10,10,10,10,10,10)));
        taskMock1.monetki.put(8,new ArrayList<>(List.of(10,10,10,10,10,10,10,10,10,10)));
        taskMock1.monetki.put(9,new ArrayList<>(List.of(10,10,10,10,10,10,10,10,10,10)));
        taskMock1.monetki.put(10,new ArrayList<>(List.of(10,10,10,10,10,10,10,10,10,10)));

        System.out.println(stopka(taskMock1.monetki));
    }
}
