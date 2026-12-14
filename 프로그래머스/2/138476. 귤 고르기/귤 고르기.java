import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution {

    public int solution(int k, int[] tangerine) {
        int answer = 0;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < tangerine.length; i++) {
            map.put(tangerine[i], map.getOrDefault(tangerine[i], 0) + 1);
        }

        List<Integer> count = map.values().stream().sorted(Comparator.reverseOrder()).toList();

        for (int n : count) {
            k -= n;
            answer++;

            if (k <= 0) {
                break;
            }
        }
        return answer;
    }
}