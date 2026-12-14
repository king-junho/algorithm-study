import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class P190 {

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

    /*
    1.19:50 시작 ~ 19:55분 종료
    Map<Integer, Integer> map에다가 <귤 크기, 귤 개수>를 넣고
    각 개수 크기별 리스트를 정렬하여 높은 개수만큼 깎으면서 종류 type++

    2. 시간 & 공간 복잡도
        시간 복잡도 : O(NlogN) :
        공간 복잡도 : O(N) :
    3. 자료구조
    Map<Integer, Integer> map

    */
    public static void main(String[] args) {
        P190 s = new P190();

        int k = 6;
        int[] tangerine = {1, 3, 2, 5, 4, 5, 2, 3};
        System.out.print(s.solution(k, tangerine));
    }
}
