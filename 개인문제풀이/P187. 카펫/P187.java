import java.util.*;

public class P187 {
    public int[] solution(int brown, int yellow) {
        int[] answer = new int[2];
        int horizontal=brown/2;
        int vertical= brown%2==0 ? 2 : 3;

        while(horizontal>=vertical){
            if((horizontal-2)*(vertical-2)==yellow){
                answer[0]=horizontal;
                answer[1]=vertical;
                break;
            }
            horizontal--;
            vertical++;
        }

        return answer;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.12:45 시작 ~ 12:55분 종료
    (브라운 절반, 2)부터 가로 길이 == 세로 길이 될 때까지 가로-- 세로 ++ 하면서 만족하는 경우 찾기
    만족하는 경우는 (가로-2)*(세로-2) 값이 == 노란색 개수와 맞을 때 N/2만큼 반복된다.


    2. 시간 & 공간 복잡도
    시간 복잡도 : O(N) :
    공간 복잡도 : O(1) :

    3. 자료구조
    */


        Solution s = new Solution();
        int brown = 24;
        int yellow = 24;
        System.out.println(Arrays.toString(s.solution(brown, yellow)));
  }
}
