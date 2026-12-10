import java.util.*;

class Solution {
    public String removeKdigits(String nums, int k) {
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < nums.length(); i++) {
            char curr = nums.charAt(i);
            while (!stack.isEmpty() && k > 0 && stack.peekLast() > curr) {
                stack.removeLast();
                k--;
            }
            stack.addLast(curr);
        }

        while (!stack.isEmpty() && k > 0) {
            stack.removeLast();
            k--;
        }

        StringBuilder sb = new StringBuilder();
        boolean leadingZero = true;
        for (char c : stack) {
            if (leadingZero && c == '0') {
                continue;
            }
            leadingZero = false;
            sb.append(c);
        }

        return sb.length() == 0 ? "0" : sb.toString();
    }
}