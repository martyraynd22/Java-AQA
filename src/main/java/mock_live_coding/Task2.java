package mock_live_coding;

public class Task2 {
    //Поиск максимума в массиве

    public static int findMax(int[] m){
        int max = m[0];
        if (m == null || m.length == 0){
            throw new IllegalArgumentException("Нельзя использовать пустой массив или массив который null");
        }
        for (int i = 1; i < m.length ; i++){
            if (m[i] > max){
                max = i;
            }
        }
        return max;
    }

    //Поиск минимума в массиве

    public static int findMin(int[] m){
        int min = m[0];
        if (m == null || m.length == 0){
            throw new IllegalArgumentException("Нельзя использовать пустой массив или массив который null");
        }
        for (int i = 1; i < m.length ; i++){
            if (m[i] < min){
                min = i;
            }
        }
        return min;
    }

    public static void main(String[] args) {
        int[] nums = {0,1,2,3,4,5,6};
        int[] nums1 = {2};
        int[] nums2 = {};

        System.out.println(findMax(nums));
        System.out.println(findMin(nums));
        System.out.println(findMax(nums1));
        System.out.println(findMin(nums1));
        System.out.println(findMax(nums2));
    }
}
