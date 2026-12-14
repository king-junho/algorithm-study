import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {
    public String solution(String number, int k) {
        StringBuffer sb = new StringBuffer();
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < number.length(); i++) {
            int num = number.charAt(i) - '0';

            while (!stack.isEmpty() && stack.peek() < num && k > 0) {
                stack.pop();
                k--;
            }

            stack.push(num);
        }

        while (k > 0) {
            stack.pop();
            k--;
        }

        while (!stack.isEmpty()) {
            sb.append(stack.pollLast());
        }
        return sb.toString();
    }
}