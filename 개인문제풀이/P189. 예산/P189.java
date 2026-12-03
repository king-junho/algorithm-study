import java.util.*;

public class P189 {
    public int solution(int[] d, int budget) {
        Arrays.sort(d);
        int answer = 0;
        int sum=0;

        for(int i=0; i<d.length; i++){
            sum+=d[i];
            if(sum>budget){
                break;
            }
            answer++;
        }
        return answer;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.10:35 시작 ~ 10:40분 종료
    배열 정렬 후 sum 값이 budget보다 크면 종료
    아니라면 count++

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(NlogN) : 정렬 후 배열 탐색
    공간 복잡도 : O(N) :

    3. 자료구조
    int[] d
    */


        Solution s = new Solution();
        int[] d = {1,3,2,5,4};
        int budget=9;
        System.out.println(s.solution(d,budget));
  }
}
