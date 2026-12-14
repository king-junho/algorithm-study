import java.util.PriorityQueue;

public class P174 {

    public int solution(int[] scoville, int K) {
        int answer = 0;

        PriorityQueue<Long> pq = new PriorityQueue<>();
        for (int i = 0; i < scoville.length; i++) {
            pq.add((long) scoville[i]);
        }

        if (pq.peek() >= K) {
            return answer;
        }

        while (pq.size() >= 2) {
            long first = pq.poll();
            long second = pq.poll();

            long newScoville = first + (second * 2);
            pq.add(newScoville);
            answer++;

            if (pq.peek() >= K) {
                return answer;
            }
        }

        return -1;
    }

    /*
    1.18:10 시작 ~ 18:23분 종료
    PriorityQueue에 각 값을 넣고 제일 작은 것과 2번째로 작은 것 빼서 pq에 새로운 값으로 넣기
    pq.size()가 2보다 작아지면 종료, pq가 비어있으면 return -1 남아 있는 값이 k보다 크거나 같으면 return answer

    2. 시간 & 공간 복잡도
        시간 복잡도 : O(NlogN) : N개의 원소를 PriorityQueue에 넣고 빼는 연산을 반복
        공간 복잡도 : O(N) : PriorityQueue에 N개의 원소를 저장
    3. 자료구조
    PriorityQueue<Integr> pq
    */
    public static void main(String[] args) {
        P174 s = new P174();

        int[] scoville = {1, 2, 3, 9, 10, 12};
        int k = 7;
        System.out.println(s.solution(scoville, k));
    }
}
