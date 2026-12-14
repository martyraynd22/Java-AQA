package mock_live_coding;

public class Task4 {
    //Тут почему-то не нашел задачку в Excel для решения (или же не распознал для какой задачи это нужно использовать поэтому была взять абстрактная задача из интернета)
    //Условие : даны массив чисел int[] и число target. Проверить, есть ли соседняя пара (окно длины 2) с суммой target.

    public static boolean findElementsTheSumOfWhichIsEqualTarget(int[] arr, int target) {
        if (arr == null || arr.length < 2) {
            return false;
        }
        for (int i = 1; i < arr.length; i++) {  // окно [i-1, i]
            if (arr[i - 1] + arr[i] == target) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = {0,1,2,3,4,5,6,7,8,9};
        System.out.println(findElementsTheSumOfWhichIsEqualTarget(nums,2));
        System.out.println(findElementsTheSumOfWhichIsEqualTarget(nums,17));
    }
}
