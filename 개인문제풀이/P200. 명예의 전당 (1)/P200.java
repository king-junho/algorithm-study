import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class P200 {
    public int[] solution(int k, int[] score) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.comparingInt(x -> x));
        int[] answer = new int[score.length];
        int idx=0;

        for(int n : score){
            if(pq.size()==k){
                if(pq.peek()<n){
                    pq.remove();
                    pq.offer(n);
                }

            }else{
                pq.offer(n);
            }

            answer[idx++]=pq.peek();
        }
        return answer;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.17:15 시작 ~ 17:25분 종료
    PriorityQueue에 크기 순서대로 넣자
    size가 k와 같고 제일 작은놈보다 크면 작은 놈 빼고 queue에 넣자

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(NlogN) :
    공간 복잡도 : O(N) :

    3. 자료구조
    int[] score
    PriorityQueue<Integer> pq
    */

        P200 s = new P200();
        int k = 3;
        int[] score = {10, 100, 20, 150, 1, 100, 200};

        System.out.println(Arrays.toString(s.solution(k, score)));
  }
}
