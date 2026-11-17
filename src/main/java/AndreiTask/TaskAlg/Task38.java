package AndreiTask.TaskAlg;

import java.util.*;
import java.util.stream.Collectors;

import static AndreiTask.TaskAlg.Task1.isPalindrome;

public class Task38 {

    public static boolean isPalindrome(String string){
        if(string == null){
            throw new NullPointerException("Нельзя использовать null");
        }
        if (string.isEmpty()){
            throw new IllegalArgumentException("Нельзя использовать пустую строку");
        }
        String reverse = new StringBuilder(string).reverse().toString().trim().replace(",","").replace(" ","");
        String old = string.trim().replace(",","").replace(" ","");
        return old.equalsIgnoreCase(reverse);
    }

    public static Optional <Map.Entry<String,Integer>> findwinner(List<String> list){
        Map<String,Integer> map = new HashMap<>();
        for (String contry : list){
            map.merge(contry, 1, Integer ::sum);
        }
        return map.entrySet().stream().max(Map.Entry.comparingByValue());
    }


   public static int noDuble(int [] numbers){
        Map<Integer,Integer> map = new HashMap<>();
        for (int i : numbers){
            map.merge(i,1, Integer :: sum);
        }
        List<Integer> k = map.entrySet().stream()
                .filter(s -> s.getValue() == 1)
                .map(Map.Entry :: getKey)
                .collect(Collectors.toUnmodifiableList());
        if(k.isEmpty()){
            return -1;
        }
        else {
            return k.getFirst();
        }
        }





    public static void main(String[] args) {
        List<String> list1 = new ArrayList<>(List.of("Дания","Дания","Дания","Россия", "Россия","США"));
        int [] numbers = {1,1,1,3,4,3,4};
        System.out.println(findwinner(list1));

        String a = " AbBA ";
        String b = "KATYA";
        String c = null;
        String d = "";

        System.out.println(isPalindrome(a));
        System.out.println(noDuble(numbers));

    }
}
