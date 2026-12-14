package mock_live_coding;

import java.util.*;

public class Task6 {
    private static final Map<Character, Character> PAIRS = Map.of(
            ')', '(', ']', '[', '}', '{'
    );

    public static boolean isValid(String s) {
        if (s == null || s.length() % 2 != 0) return false;

        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (PAIRS.containsValue(c)) {
                stack.push(c);
            } else if (PAIRS.containsKey(c)) {
                if (stack.isEmpty() || stack.pop() != PAIRS.get(c)) return false;
            } else {
                return false;
            }
        }
        return stack.isEmpty();
    }
}
