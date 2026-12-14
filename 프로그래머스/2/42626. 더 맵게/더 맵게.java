import java.util.PriorityQueue;

public class Solution {

    public int solution(int[] scoville, int K) {
        int answer = 0;

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 0; i < scoville.length; i++) {
            pq.add(scoville[i]);
        }

        if (pq.peek() >= K) {
            return answer;
        }
        
        while (pq.size() >= 2) {
            int first = pq.poll();
            int second = pq.poll();

            int newScoville = first + (second * 2);
            pq.add(newScoville);
            answer++;

            if (pq.peek() >= K) {
                return answer;
            }
        }

        return -1;
    }
}