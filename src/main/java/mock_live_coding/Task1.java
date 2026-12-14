package mock_live_coding;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task1 {
    //Подсчет частоты элементов

    public static <T> Map<T, Integer> countElements(List<T> list){
        Map<T, Integer> countElements = new HashMap<>();
        for (T e : list){
            countElements.merge(e, 1, Integer::sum);
        }
        return countElements;
    }

    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>(List.of("banana","banana","apple","raspberry"));
        System.out.println(countElements(fruits));
    }
}
