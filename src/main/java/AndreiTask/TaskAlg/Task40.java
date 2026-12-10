package AndreiTask.TaskAlg;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class Task40 {
    public static int findMaxint (int[] nums) {
        int chicslo = -1;
        List<Integer> list = Arrays.stream(nums)
                .boxed()
                .collect(Collectors.toList());

        List<Integer> positive  = list.stream()
                .filter(n -> n > 0 )
                .toList();

        for (int num : positive){
            if (list.contains(-num)){
                if (num > chicslo){
                    chicslo = num;
                }
            }
        }
        return chicslo;
    }

    public static void main(String[] args) {
        int [] nums = {-1,1,-5,5,6,2,-10};
        System.out.println(findMaxint(nums));
    }
}
