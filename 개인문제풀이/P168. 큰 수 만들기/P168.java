import java.util.ArrayDeque;
import java.util.Deque;

public class P168 {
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

    /*
    1.20:05 시작 ~ 20:20분 종료
    앞자리가 크면 클수록 가장 큰 숫자가 됨
    앞자리 숫자부터 stack에 집어 넣으면서 비어이지 않고 && 앞선 숫자가 지금 넣을 숫자보다 작으면 pop하고 숫자 넣기
    k개 만큼 다 제거했으면 그 다음 숫자는 순서대로 넣고
    만약 다 돌았는데 x개 만큼만 제거했다면 n-x개 만큼 뒤에 문자열 제외

    2. 시간 & 공간 복잡도
        시간 복잡도 : O(L) :
        공간 복잡도 : O(1) :
    3. 자료구조
    */
    public static void main(String[] args) {
        P168 s = new P168();

        String number = "1924";
        int k = 2;
        System.out.println(s.solution(number, k));
    }
}
