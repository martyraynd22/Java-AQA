package mock_sobes_oop;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task1 {
    public static int digital_root(int n) {
        while (n > 9) {
            int nums = 0;
            while (n > 0) {
                nums += n % 10;
                n = n / 10;
            }
            n = nums;
        }
        return n;
    }

    public static void main(String[] args) {
        System.out.println(digital_root(493193));
    }
}