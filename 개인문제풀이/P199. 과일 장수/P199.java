import java.util.Arrays;

public class P199 {
    public int solution(int k, int m, int[] score) {
        int answer = 0;
        Arrays.sort(score);
        int count=0;
        for(int i=score.length-1; i>=0; i--){
            count++;

            if(count%m==0){
                answer+=score[i]*m;
            }
        }
        return answer;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.17:00 시작 ~ 17:10분 종료
    오름차순으로 정렬하고
    각 m개의 개수만큼 담길 때 해당 값 * m으로 점수 더하기

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(NlogN) :
    공간 복잡도 : O(N) :

    3. 자료구조
    int[] score
    */

        P199 s = new P199();
        int k = 3;
        int m = 4;
        int[] score = {1,2,3,1,2,3,1};

        System.out.println(s.solution(k,m,score));
  }
}
