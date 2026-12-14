package mock_live_coding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task3 {
    //Удаления дубликатов из листа

    public static <T> List<T> deleteDuplecate(List<T> list){
        if (list == null){
            return List.of();
        }
        return list.stream()
                .distinct()
                .collect(Collectors.toList());
    }

    //Удаление дублиактов в массиве

    public static int [] deleteDplecate1(int[] m){
        if (m == null || m.length == 0) {
            return new int[0];
        }
        return Arrays.stream(m).distinct().toArray();
    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(1,1,1,2,2,3,4,5));
        int[] nums = {0,0,0,1,2,3,4,5,5,6,6,6,6,};

        System.out.println(deleteDuplecate(list));
        System.out.println(Arrays.toString(deleteDplecate1(nums)));
    }
    }
